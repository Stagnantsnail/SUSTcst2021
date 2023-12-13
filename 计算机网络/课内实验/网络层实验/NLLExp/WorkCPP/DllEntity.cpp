/****************************************
 *	文件名：	DllEntity.cpp	*
 *	最后修改日期：	1/22/2004	*
 ****************************************/
#pragma hdrstop
#include <..\include\DllEntity.h>
#include <string.h>

//---------------------------------------TDLLEntity成员函数

#pragma package(smart_init)

void TDLLNetEntity::MakeConnect()
{
        if (iStatus!=DISCONNECTED)
                iStatus=DISCONNECTED;
        Frame frm;
        frm.info=new unsigned char[3];
        LFS=LAR=0;
        LFR=1;
        iStatus=CONNECTING;
        makeREQframe(frm);
        SendFrame(frm);
//        ::SendMessage((m_PhlCom->port->m_pOwner)->Handle, WM_NLL_ARRIVED,
//                'd', (LPARAM)m_PhlCom->port->m_nPortNr-1);
}

//---------------------------------------
void TDLLNetEntity::makeACKframe(Frame &frm)
{       //生成ACK帧
        char unsigned cbuf[32];

        memset(&cbuf,0,10);
        cbuf[0]=0x7e;
//        memcpy(cbuf[1],2,4);
        cbuf[1]=2;
        cbuf[2]=ACK;
        cbuf[3]=LFS;
        if (LFR==0)
                cbuf[4]=LIMITWIN-1;
        else
                cbuf[4]=LFR-1;
        cbuf[5]='O';
        cbuf[6]='K';
        cbuf[7]=makechsum(&cbuf[1],6);
        BufferToFrame(cbuf,frm);
}

//---------------------------------------
void TDLLNetEntity::makeREQframe(Frame &frm)
{       //生成REQ帧
        char unsigned cbuf[10];
        memset(&cbuf,0,10);
        cbuf[0]=0x7e;
        cbuf[1]=3;
        cbuf[2]=REQ;
        cbuf[3]=++LFS % LIMITWIN;
        if (LFR==0)
                cbuf[4]=LIMITWIN-1;
        else
                cbuf[4]=LFR-1;
        cbuf[5]='R';
        cbuf[6]='E';
        cbuf[7]='Q';
        cbuf[8]=makechsum(&cbuf[1],7);
        BufferToFrame(cbuf,frm);
}

void TDLLNetEntity::makeDataframe(Frame &frm,unsigned char *cPtr,int len)
{       //生成数据帧
        char unsigned cbuf[MAX_PKT+10];
        memset(&cbuf,0,MAX_PKT);

        LFS=++LFS % LIMITWIN ;  //DATA/REQ帧，修改发送序号
        cbuf[0]=0x7e;
        cbuf[1]=len;
        cbuf[2]=DATA;
        cbuf[3]=LFS;
        if (LFR==0)
                cbuf[4]=LIMITWIN-1;
        else
                cbuf[4]=LFR-1;
        memcpy(&cbuf[5],cPtr,len);
        cbuf[len+5]=makechsum(&cbuf[1],len+6-2);
        BufferToFrame(cbuf,frm);
}


//---------------------------------------
void TDLLNetEntity::Receivedata()
 {    //从指定的PHLSAP中接收一个字符
        EnterCriticalSection(&m_csCommunicationSync);
        if (!m_PhlCom->m_phlSAP->isUpEmpty())
        {
                int iLength;
                TNetMSG *mymsg;
                unsigned char *cpParameter;
                mymsg=&(m_PhlCom->m_phlSAP->getUp());
                iLength=mymsg->iLength;
                cpParameter=new unsigned char[iLength];
                memcpy(cpParameter,mymsg->cpParameter,iLength);
                //判断收到的数据属于一帧的哪部分,构造帧
                if (m_bReceiving)  //正在接收一帧数据之中
                {
                        //帧长度越过最大长度?
                        if ((iCurrentFrameLength >= ReceiveBuffer[1]+6 )&& !m_bNewFrame)
                            m_bReceiving=false;  //出错丢弃 ,不再接收
                        else
                         //最后一个字节,求校验和
                        //校验字段,求校验和
                            if(iCurrentFrameLength== ReceiveBuffer[1]+5)
                               if (makechsum(&ReceiveBuffer[1],iCurrentFrameLength-1)!= cpParameter[0])
                                       m_bReceiving=false;  //出错丢弃 ,不再接收
                               else
                                   {
                                        ReceiveBuffer[iCurrentFrameLength++]=cpParameter[0];
                                        //一帧接收完成,向上传递
                                        ProcessFrame();
                                        //准备接收下一帧
                                        m_bNewFrame=false;
                                        m_bReceiving=false;
                                        }
                            else
                                {
                                if (iCurrentFrameLength==1)  //长度字段
                                        m_bNewFrame=false;
                                ReceiveBuffer[iCurrentFrameLength++]=cpParameter[0];
                                }
                }
                else
                        if  (cpParameter[0]==0x7e) //起始标志
                        {
                                m_bNewFrame=true;
                                m_bReceiving=true;
                                memset(ReceiveBuffer,0,MAX_PKT+10);
                                iCurrentFrameLength=0;
                                ReceiveBuffer[iCurrentFrameLength++]=0x7e;
                                }
                                //最后一个字节,求校验和
                delete mymsg;
                delete cpParameter;
                }
        LeaveCriticalSection(&m_csCommunicationSync);
}

//---------------------------------------成员函数Senddata
void TDLLNetEntity::SendFrame(Frame &frm)
 {
        unsigned char  buf[MAX_PKT];
        FrameToBuffer(frm,buf);
        TNetMSG *m_Dllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,buf[1]+6,buf);
        m_dllSAP->putDown(m_Dllmsg);
 }


//计算校验字段,采用1的补码算法
unsigned char TDLLNetEntity::makechsum(unsigned char *buf,int count)
{
        register int sum;
        unsigned char s;
        sum=0;
        while (count--)
        {
        sum+=*buf++;
        if (sum & 0xFFFFFF00)
        {
                //产生进位,加到最后一位上
                sum &=0xFF;
                sum++;
                }
        }
        s=~(sum& 0xFF);
        return s;
}

//-----------------------------------
void FrameToBuffer(Frame &frm,unsigned char *buf)
{
                buf[0]=frm.cFlag;
                buf[1]=frm.iFlength;
                buf[2]=frm.kind;
                buf[3]=frm.seq;
                buf[4]=frm.ack;
                memcpy(&buf[5],frm.info,frm.iFlength);
                buf[5+frm.iFlength]=frm.cFcs;
}
//---------------------------------------
void BufferToFrame(unsigned char *buf,Frame &frm)
{
                frm.cFlag=buf[0];
                frm.iFlength=buf[1];
                frm.kind=(frame_kind)buf[2];
                frm.seq=buf[3];
                frm.ack=buf[4];
                memcpy(frm.info,&buf[5],buf[1]);
                frm.cFcs=buf[5+frm.iFlength];
}

//---------------------------------------成员函数ProcessFrame
void TDLLNetEntity::ProcessFrame()
{
               Frame frm;
               unsigned char buf[MAX_PKT+10];
               frm.info=new unsigned char[2];
               switch (ReceiveBuffer[2])
               {
               case  DATA:                      //数据帧
                        {
                        if (ReceiveBuffer[3]==LFR)      //是期待接收的帧前一帧?
                        {       //是,向上指示,否则丢弃
                                //修改期待的接收帧号
                                LFR=++LFR % LIMITWIN ;
                                TNetMSG *m_Dllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,
                                                ReceiveBuffer[1]+6,ReceiveBuffer);
                                m_dllSAP->putUp(m_Dllmsg);//向上指(显)示数据帧
                                //修改LAR,用已收到的帧序号seq更新LAR(ACK),并回送ACK
                                LAR=ReceiveBuffer[3];
//                                ::SendMessage((m_PhlCom->port->m_pOwner)->Handle, WM_PHL_ARRIVED,
//                                        'd', (LPARAM)m_PhlCom->port->m_nPortNr-1);
                        }
                        makeACKframe(frm);
                        SendFrame(frm);
                        //发送DLL层下行数据到达消息
//                        ::SendMessage((m_PhlCom->port->m_pOwner)->Handle, WM_NLL_ARRIVED,
//                                'd', (LPARAM)m_PhlCom->port->m_nPortNr-1);
                        }
                         break;
               case  REQ:                               //请求连接帧
                        {
                        if ((iStatus==DISCONNECTED)||(iStatus==CONNECTING))
                                iStatus=CONNECTED;
                        TNetMSG *m_Dllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,
                                                ReceiveBuffer[1]+6,ReceiveBuffer);
                        m_dllSAP->putUp(m_Dllmsg);      //向上指(显)示该帧
                        //修改当前状态变量
                        LFS=LAR=0;
                        LFR=2;
//                        ::SendMessage((m_PhlCom->port->m_pOwner)->Handle, WM_PHL_ARRIVED,
//                                'r', (LPARAM)m_PhlCom->port->m_nPortNr-1);
                        makeACKframe(frm);        //发送同意连接帧
                        SendFrame(frm);
//                        ::SendMessage((m_PhlCom->port->m_pOwner)->Handle, WM_NLL_ARRIVED,
//                                'r', (LPARAM)m_PhlCom->port->m_nPortNr-1);
                        }
                        break;
               case  ACK:                               //响应帧
                        {
                        if (iStatus==CONNECTING)
                                iStatus=CONNECTED;
                        TNetMSG *m_Dllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,
                                                ReceiveBuffer[1]+6,ReceiveBuffer);
                        m_dllSAP->putUp(m_Dllmsg);      //向上指(显)示该帧
                        //通知ACK帧到达
                        ReceiveACKFrame(ReceiveBuffer[4]);
//                       ::SendMessage((m_PhlCom->port->m_pOwner)->Handle, WM_ACK_ARRIVED,
//                                (WPARAM)ReceiveBuffer[4], (LPARAM)m_PhlCom->port->m_nPortNr-1);

//                        ::SendMessage((m_PhlCom->port->m_pOwner)->Handle, WM_PHL_ARRIVED,
//                                'r', (LPARAM)m_PhlCom->port->m_nPortNr-1);

                        //修改LAR,用已收到的ACK帧序号更新LAR
                        LAR=ReceiveBuffer[4];
                        break;
                        }
                 }
        delete frm.info;
}

bool TDLLNetEntity::canSendFrame()
{
        if (LAR<=LFS)
                return ((LAR+SWS)>LFS);
        else
                return (((LAR+SWS)%LIMITWIN) >LFS);
}

void TDLLNetEntity::setPhl(TPHLComNetEntity *phl)
{
        m_PhlCom=phl;
}

void BufferToFrame(unsigned char *buf,Frame *frm)
{
                frm->cFlag=buf[0];
                frm->iFlength=buf[1];
                frm->kind=(frame_kind)buf[2];
                frm->seq=buf[3];
                frm->ack=buf[4];
                memcpy(frm->info,&buf[5],buf[1]);
                frm->cFcs=buf[5+frm->iFlength];
}

//-----------------------------------
void FrameToBuffer(Frame *frm,unsigned char *buf)
{
                buf[0]=frm->cFlag;
                buf[1]=frm->iFlength;
                buf[2]=frm->kind;
                buf[3]=frm->seq;
                buf[4]=frm->ack;
                memcpy(&buf[5],frm->info,frm->iFlength);
                buf[5+frm->iFlength]=frm->cFcs;
}

void toBits(char c, char *bits)
// 把指定字符转换成二进制形式表示的字符串，用于显示协议信息
// 调用参数：c是指定字符，bits是指向转换结果缓冲区（至少9字节）的指针
{
	for(int i=0; i<8; i++)
		bits[i]='0' + ((c & (1<<(7-i))) >> (7-i));
}

void TDLLNetEntity::DisConnect()
{
        iStatus=DISCONNECTED;
}

bool TDLLNetEntity::isConnecting()
{
        if(iStatus==CONNECTED)
                return true;
        else
                return false;
}
//---------------------------------------------------------------------------



bool TDLLNetEntity::repeatSend(int seq)
{
//超时重发,seq为超时的序号.
//协议：滑动窗口协议，发送窗口大小为SWS，接收窗口大小为1
        int iLength;
        unsigned char cpBuffer[1024];
        Frame *frm;

         //从发送队列中读取一帧(该帧还保留在队列中)
        EnterCriticalSection(&m_csCommunicationSync);
        //要修改发送队列，进入临界区，以便互斥访问

        if (!SendBuffer->Count==0)
        {

          for(int i=0 ;i<iSend;i++)
          {
           //从发送队列中读取一帧(该帧还保留在队列中)
           //该帧的发送序号与超时帧序号一致?
           frm=(Frame*)SendBuffer->Items[i];

           if (frm->seq==seq)//是最先发送的序号帧？
           //是重发，不是暂不发送等先前发送的帧发送后再发,这与协议有关
             {  //找到该帧
                if (timeout[frm->seq%LIMITWIN].iRepeatCount>=20)
                {   //重发次数达20次,丢弃该帧,报告出错。
                     timeout[frm->seq%LIMITWIN].bTiming=false;
                     //清除发送缓冲区
                     for(int i=0;i<SendBuffer->Count;i++)
                        {
                                frm=(Frame*)SendBuffer->Items[0];
                                timeout[frm->seq%LIMITWIN].bTiming=false;
                                SendBuffer->Delete(0);
                                }
                     iSend=0;

                     LeaveCriticalSection(&(m_csCommunicationSync));
                     return false;  //重发出错
                }
                else{
                    if (m_PhlCom->CanSend()){
                        //如果物理层发送缓冲不满，可以发送
                        FrameToBuffer(frm,cpBuffer);
                        //在物理层数据中加入模拟错误
                        for (int i=0;i<frm->iFlength;i++)
                             cpBuffer[5+i]=m_PhlCom->withError(cpBuffer[5+i]);
                        //发送
                        for (int i=0;i<frm->iFlength+6;i++)
                             m_PhlCom->Senddata(cpBuffer[i]);
                        }
                    //重置定时器计数值
                    timeout[frm->seq%LIMITWIN].iCurrentTime=TIMEOUT;
                    timeout[frm->seq%LIMITWIN].iRepeatCount++;
                    }
                }
                 break;

           }
        }
        LeaveCriticalSection(&(m_csCommunicationSync));

        return true;            //重发成功
}

void TDLLNetEntity::SendToPhl()
{
        Frame *frm;

        int iLength;
//        TNetMSG *mymsg;
        unsigned char *cpParameter;
        cpParameter=new char[512+10];

        EnterCriticalSection(&(m_csCommunicationSync));
        //要修改发送队列，进入临界区，以便互斥访问
        if(m_PhlCom->CanSend())
        //物理层发送缓冲区不满，可以发送
            if (!m_dllSAP->isDownEmpty())
            {
            //从DLLSAP下行队列中取一帧(该帧还保留在队列中)
                TNetMSG *mymsg;

                mymsg=&(m_dllSAP->getDown());
                iLength=mymsg->iLength;
                memcpy(cpParameter,mymsg->cpParameter,iLength);
                if ( cpParameter[2]==DATA||cpParameter[2]==REQ)
                {    //DATA帧或REQ帧放到发送缓冲区，应答帧ACK不保存
                        frm=new Frame;
                        frm->info=new char[cpParameter[1]];
                        BufferToFrame(cpParameter,frm);
                        SendBuffer->Add(frm);
                        ++ iSend;
                }

                //在物理层加入模拟发送错误
                for (int i=0;i<cpParameter[1];i++)
                        cpParameter[5+i]=m_PhlCom->withError(cpParameter[5+i]);
                if ( cpParameter[2]==DATA||cpParameter[2]==REQ)
                //对DATA帧和REQ帧,求窗口大小,还可以发送一帧?
                    {
                        if(canSendFrame())
                         {   //是,还可以发送一帧
                               //发送
                               for(int i=0;i<iLength;i++)
                                        m_PhlCom->Senddata(cpParameter[i]);
                                }
                        //发送数据帧后,启动超时定时器, 设置超时计时器
                        if (iSend<=LIMITWIN)
                           {
                           timeout[frm->seq].iCurrentTime=TIMEOUT;
                           timeout[frm->seq].iRepeatCount=0;
                           timeout[frm->seq].bTiming=true;
                           }
                        }
                else //是ACK帧直接发送,不需保存并使用定时器
                        for (int i=0;i<iLength;i++)
                             m_PhlCom->Senddata(cpParameter[i]);
                if (mymsg)
                        delete mymsg;
                }
        LeaveCriticalSection(&(m_csCommunicationSync));
        delete cpParameter;
}

void TDLLNetEntity::ReceiveACKFrame(seq_nr Seq)
{
        int iLength,n;
        Frame *frm;

        if (SendBuffer->Count<=0)
                return;

        EnterCriticalSection(&m_csCommunicationSync);
        //修改发送队列，进入临界区，以便互斥访问
        for(n=0 ;n<iSend;n++)
          {
           //从发送缓冲队列中找到该帧(该帧还保留在队列中)
           frm=(Frame *)SendBuffer->Items[n];
           if (Seq==frm->seq)  //该帧的发送序号与确认序号一致?
                break;
           }
        if (n<iSend)
           {
           for(int  j=0; j<=n;j++) //从发送队列中删除该帧及以前发送的帧
           {
                //删除已收到应答的帧
                frm=(Frame *)SendBuffer->Items[0];
                timeout[frm->seq%LIMITWIN].bTiming=false;
                SendBuffer->Delete(0);
                iSend--;
                //将没有进入发送窗口的帧进入发送状态（启动定时器）
                if (iSend>=LIMITWIN){
                        frm=(Frame *)SendBuffer->Items[LIMITWIN-1];
                        timeout[frm->seq%LIMITWIN].bTiming=true;
                        timeout[frm->seq%LIMITWIN].iCurrentTime=TIMEOUT;
                        timeout[frm->seq%LIMITWIN].iRepeatCount=0;
                        }
                }
           }
      LeaveCriticalSection(&m_csCommunicationSync);
}

void TDLLNetEntity::Run()
{
        if (!m_PhlCom->m_phlSAP->isUpEmpty())
                Receivedata();
        if(!m_dllSAP->isDownEmpty())
                SendToPhl();
}
/*
void ReceiveFromNll()
{
        Frame frm;

        int iLength;
//        TNetMSG *mymsg;
        unsigned char cpParameter[MAX_PKT];
//        cpParameter=new char[MAX_PKT];

        EnterCriticalSection(&(m_csCommunicationSync));
        //要修改发送队列，进入临界区，以便互斥访问
            if (!m_dllSAP->isDownEmpty())
            {
            //从DLLSAP下行队列中取一帧(该帧还保留在队列中)
                TNetMSG *mymsg;
                mymsg=&(m_dllSAP->getDown());
                iLength=mymsg->iLength;
                memcpy(cpParameter,mymsg->cpParameter,iLength);
                frm.info=new unsigned char[iLength];

               makeDataframe(frm,cpParameter,iLength);
                SendFrame(frm);
//                unsigned char buf[MAX_PKT];
                FrameToBuffer(frm,buf);
                TNetMSG *m_Dllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,iLength,buf);
//                m_dllSAP->putDown(m_Dllmsg);

                delete mymsg;
                }
        LeaveCriticalSection(&(m_csCommunicationSync));
//        delete cpParameter;
}

*/
