//---------------------------------------------------------------------------
#pragma hdrstop

#include <fstream.h>
#include <strstream.h>
#include <iostream.h>

#include "..\include\NllEntity.h"
#include "..\include\FtpClass.h"
//---------------------------------------------------------------------------
#pragma package(smart_init)
//----------------------------------------
void TNLLNetEntity::readroute()
{
        #define MAXITEMS 100		// 路由表最大表项数
        #define MAXLINE  81             // 路由表文件最大行长度
        char fileName[]=".\\route_tab.cfg";
	fstream fst(fileName, ios::in);	// 只读方式打开指定文件，建立文件流对象
	int i=0;
	char line[MAXLINE], *fstr;
	TRouteItem route[MAXITEMS];

	if(fst.fail()) return;
	fst.getline(line,MAXLINE);
	while(!fst.fail()&&!fst.eof())	// 当文件有内容时
	{
		fstr=line;
		while(*fstr==' '||*fstr=='\t')// 删除行首空字符
                        fstr++;
		if(!(*fstr=='\0'||*fstr=='#'))// 行首不空且非注释符
		{
			istrstream is(fstr);
			is>>route[i].cHostAddr>>route[i].cPort;
			i++;
		}
		fst.getline(line,MAXLINE);
	}
	iRouteEntries=i;
	if(iRouteEntries)		// 如果有路由表项，保存之
	{
		routeTab=new TRouteItem[iRouteEntries];
		for(i=0;i<iRouteEntries;i++)
			routeTab[i]=route[i];
	}
        #undef MAXLINE
        #undef MAXITEMS
}
//----------------------------------------
void TNLLNetEntity::setDll(TDLLNetEntity *dll, int nport)
{
        m_Dll[nport]=dll;
}
//----------------------------------------
void TNLLNetEntity::purgeroute()
{
        delete  routeTab;
        iRouteEntries=0;
}
//----------------------------------------
void TNLLNetEntity::makePacket(TPacket &pkt,TIPheader &hdr,unsigned char *buf, int len)
{
        memcpy(&pkt.IpHdr,&hdr,sizeof(TIPheader));
        memcpy(&pkt.Info,buf,len);
}
//----------------------------------------
void TNLLNetEntity::sendPacket(TPacket & pkt)
{
        unsigned char  *ptr;
        int len=pkt.IpHdr.Dlen+sizeof(TIPheader);
        unsigned char  *buf=new unsigned char[len];
        ptr=buf;
        memcpy(ptr,&pkt.IpHdr,sizeof(TIPheader));ptr=ptr+sizeof(TIPheader);
        memcpy(ptr,&pkt.Info,pkt.IpHdr.Dlen);
        int n_port;
        unsigned char q[4];
        memcpy(q,&pkt.IpHdr.dest,4);

        n_port=findroute(pkt.IpHdr.dest);
        if (n_port==-1)//找不到指定路由
        //查找默认路由
        {
                IPhost dest;
                memset(&dest,0,4);
                memcpy(&dest,"*",1);
                n_port=findroute(dest);
                if (n_port==-1)//如不存在,丢弃
                        return;
        }
        if (n_port>MAX_PORTS)
                return;

        //成帧
        Frame frm;
        frm.info=new unsigned char[len];
        m_Dll[n_port]->makeDataframe(frm,buf,len);
               //发送帧
        m_Dll[n_port]->SendFrame(frm);
        delete buf;
}
//----------------------------------------
void TNLLNetEntity::senddata(unsigned char  *cPinfo,IPhost &dest,int len)
{
//make header
        TPacket  pkt;
        TIPheader  phdr;
        unsigned char *cPtr;
        unsigned short  len1,offset;

        cPtr=cPinfo;
        //设置数据报首部,以部分各个分片相同
        phdr.vers_hlen=IPVERS;
        phdr.vers_hlen=phdr.vers_hlen|sizeof(TIPheader);
        memcpy(&phdr.source,&localaddr,sizeof(IPhost));
        memcpy(&phdr.dest,&dest,sizeof(IPhost));

        phdr.type=0xe;
        phdr.TTL=0xf;
//        phdr.prot=0;

        phdr.ident=iIdentify++;         //设置下一个数据包的标识
        if (iIdentify==0xFFFF) iIdentify=1;
        len1=len;
        offset=0;
        while   (len1>0)
        {
                if (len1>MTU){                   //需要分片?
                        phdr.Dlen=MTU;
                        phdr.frag=1;            //分片标志
                        phdr.offset=offset;
//                        phdr.chksum=makechksum(phdr); //产生校验
                        makePacket(pkt,phdr,cPtr, MTU);
                        cPtr+=MTU;
                        offset+=MTU;
                        len1=len1-phdr.Dlen;
                        }
                else{                           //不再需要分片
                        phdr.Dlen=len1;
                        phdr.frag=0;            //分片结束标志
                        phdr.offset=offset;
                        makePacket(pkt,phdr,cPtr, len1);
                        len1=0;
                        }
                sendPacket(pkt);          //发送当前分组
        }//end while
}

//----------------------------------------取本机地址
void TNLLNetEntity::setlocaladdr()
{
        #define MAXLINE  81             // 本地地址表文件最大行长度
        char fileName[]=".\\local.cfg";
	fstream fst(fileName, ios::in);	// 只读方式打开指定文件，建立文件流对象
	char line[MAXLINE], *fstr,tmp[sizeof(IPhost)]="*";

	if(fst.fail()) return;
	fst.getline(line,MAXLINE);
		fstr=line;
		while(*fstr==' '||*fstr=='\t')// 删除行首空字符
                        fstr++;
		if(!(*fstr=='\0'||*fstr=='#'))// 行首不空且非注释符
		{
			istrstream is(fstr);
			is>>tmp;
                        memcpy(&localaddr,tmp,sizeof(IPhost));
		}
}
//----------------------------------------
void TNLLNetEntity::Receivedata(int i)
{     //从数据链路层接收数据
      unsigned char buf[MTU+sizeof(TIPheader)];
      int len ,n_port;
      int iLength,iPrimitive;
      unsigned char cpParameter[MAX_PKT+20];
      Frame frm;
      frm.info= new unsigned char[MAX_PKT];
      EnterCriticalSection(&m_csCommunicationSync);

//      for(int i =0;i<MAX_PORTS;i++)
//        while(!m_Dll[i]->m_dllSAP->isUpEmpty()){
        if (!m_Dll[i]->m_dllSAP->isUpEmpty())
{                //取一帧
                TNetMSG *mymsg;

                mymsg=&(m_Dll[i]->m_dllSAP->getUp());
                iLength=mymsg->iLength;

                memcpy(cpParameter,mymsg->cpParameter,iLength);
                BufferToFrame(cpParameter,frm);
                //取出一帧的信息部
                if (frm.kind==DATA)
                {       //数据分组向上提交或转发,其他丢弃
                        TPacket pkt;
                        memcpy(&pkt,frm.info,frm.iFlength);
                        //还原一个分组
                        //取目标地址部,同时查找路由表中相应端口:
                        //是本机?存在指定路由?存在默认路由?
                        unsigned char p[4],q[4];
                        memcpy(p,&localaddr,4);
                        memcpy(q,&pkt.IpHdr.dest,4);
                        //测试是目标地址是本机?
                        bool flag=true;
                        for(int i=0;i<4;i++)
                                if(p[i]!=q[i])
                                {
                                        flag=false;
                                        break;
                                        }
                        if (flag)
                        {       //是本机,向高层提交前,先组装分组成报文
/*               memcpy(buf,&pkt.Info,pkt.IpHdr.Dlen);
               TNetMSG *m_Nllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,pkt.IpHdr.Dlen,buf);
               m_nllSAP->putUp(m_Nllmsg);//向上层SAP提交
                return;
*/
                                Assemble(pkt);
                                delete mymsg;
                        }
                        else{

                            n_port=findroute(pkt.IpHdr.dest);
                            if (n_port==-1)//找不到指定路由
                                //查找默认路由
                                {
                                IPhost dest;
                                memset(&dest,0,4);
                                memcpy(&dest,"*",1);
                                n_port=findroute(dest);
                                if (n_port!=-1)//如不存在,丢弃
                                        if (n_port<MAX_PORTS)  //合法的端口号
                                                m_Dll[n_port]->m_dllSAP->putDown(mymsg);//向下层SAP提交
                                }
                            else
                                if (n_port<MAX_PORTS)  //合法的端口号
                                       m_Dll[n_port]->m_dllSAP->putDown(mymsg);//向下层SAP提交

                        }
                        }
                }
      LeaveCriticalSection(&m_csCommunicationSync);

}
//----------------------------------------
int TNLLNetEntity::findroute(IPhost dest)
{       //寻找到路由表
        IPhost addr;
        for (int i=0;i<iRouteEntries;i++)
        {
                memset(&addr,0,sizeof(IPhost));
                memcpy(&addr,routeTab[i].cHostAddr,strlen(routeTab[i].cHostAddr));
                if(isSameAddr(dest,addr))
                        return  routeTab[i].cPort-'1';
        }
        return -1;
}
//----------------------------------------
void TNLLNetEntity::Run(int n_port)
{
        if (m_Dll[n_port]->m_dllSAP->isUpEmpty())
        //DDL上行数据队列非空,数据到达NLL,接收一个分组
                Receivedata(n_port);
}
//----------------------------------------
void TNLLNetEntity::ReceiveFromHll()
{     //从高层接收数据
      IPhost dest;
      SOCKET_INF socket;
      int iLength,iPrimitive;
      TNetMSG *mymsg;
      unsigned char *cpParameter;
      mymsg=&(m_nllSAP->getDown());
      iLength=mymsg->iLength;
      memcpy(&socket,mymsg->cpParameter,sizeof(socket));
      //取目的地址，发送
      senddata(mymsg->cpParameter,socket.dest,iLength);
      delete mymsg;
}
//----------------------------------------
TNetMSG * TNLLNetEntity::getNLLMsg()
{
        TNetMSG *mymsg;
        EnterCriticalSection(&m_csCommunicationSync);
        if (!m_nllSAP->isUpEmpty())
        {
                mymsg=&(m_nllSAP->getUp());
                LeaveCriticalSection(&m_csCommunicationSync);
        }
        else
                mymsg=NULL;
        LeaveCriticalSection(&m_csCommunicationSync);

        return mymsg;
}
//----------------------------------------
void TNLLNetEntity::Assemble(TPacket pkt)
{       //组装分组
        unsigned char buf[MTU];//+sizeof(TIPheader)];
        TNetMSG *m_Nllmsg;
        FragInfo *p,*s,*q;
        if (isSamePKT(pkt))
        //同一分组，先组装
        {
        //申请存储本分片的空间
                q=new FragInfo;
                //复制数据到申请的空间
                memcpy(&q->frgData,&pkt.Info,pkt.IpHdr.Dlen);
                //修改已保存的数据长度
                q->iMsgLength= pkt.IpHdr.Dlen;
                q->offset=pkt.IpHdr.offset;
                q->frag=pkt.IpHdr.frag;                
                //查找插入位置
                p=frghead;
                while (p!=NULL)
                        if(p->offset>pkt.IpHdr.offset)
                                break;
                        else {
                                s=p;
                                p=p->next;
                         }
                if (p==NULL){ //插入点在结尾部
                        s->next=q;
                        q->next=NULL;
                }
                else{
                        q->next=p;
                        s->next=q;
                }
                frgId.iLength=frgId.iLength+pkt.IpHdr.Dlen;
                frgId.iCount++;
        }
        else
        //新分组
        {
                q=new FragInfo;
//                frghead=new FragInfo;
                memset(&frgId,0,sizeof(FragId));//清除原有分组信息
                //复制数据报头
                memcpy(&frgId.source,&pkt.IpHdr.source,sizeof(IPhost));
                memcpy(&frgId.dest,&pkt.IpHdr.dest,sizeof(IPhost));
                frgId.ident=pkt.IpHdr.ident;
                frgId.iCount++;

                frghead=q;
                memcpy(&frghead->frgData,&pkt.Info,pkt.IpHdr.Dlen);

                frghead->iMsgLength=pkt.IpHdr.Dlen;
                frghead->offset=pkt.IpHdr.offset;
                frghead->next=NULL;
                frghead->frag=pkt.IpHdr.frag;
                //修改已保存的数据长度
                frgId.iLength=pkt.IpHdr.Dlen;
        }
        int len,i;
        p=frghead;
        len=0;
        //分组全部到达？
        while(p->next!=NULL){
                len=len+p->offset;
                p=p->next;
                }
        if(((p->iMsgLength+p->offset)==frgId.iLength)&&(p->frag==0))
        //所有分片都已到达?可以提交
        {    //复制数据
                //取出并组装成报文，删除保存的分片
                unsigned char *bufMsg,*cptr,*cp;
                bufMsg=new unsigned char [frgId.iLength];
                memset(bufMsg,0,frgId.iLength);
//                bufMsg=new unsigned char [frgId.iLength+sizeof(TIPheader)];
//                memset(bufMsg,0,frgId.iLength+sizeof(TIPheader));
                cptr=bufMsg;
//                memcpy(cptr,&pkt.IpHdr,sizeof(TIPheader));
//                cptr+=sizeof(TIPheader);
                p=q=frghead;
                while(frgId.iCount--){
                        memcpy(cptr,q->frgData,q->iMsgLength);
                        cptr+= q->iMsgLength;
                        p=q;
                        q=q->next;
                        delete p;
                        }
                //构造消息
//               m_Nllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,frgId.iLength+sizeof(TIPheader),bufMsg);
                m_Nllmsg =new TNetMSG(TNetMSG::DATA_INDICATE,frgId.iLength,bufMsg);
                m_nllSAP->putUp(m_Nllmsg);//向上层SAP提交报文
                //释放本报文占用的空间
                delete [] bufMsg;
        }
}
//----------------------------------------
bool TNLLNetEntity::isSamePKT(TPacket pkt)
{
        unsigned char p[sizeof(IPhost)],q[sizeof(IPhost)];
        if(pkt.IpHdr.ident!=frgId.ident) return false;
        if(!isSameAddr(pkt.IpHdr.source,frgId.source)) return false;
        if(!isSameAddr(pkt.IpHdr.dest,frgId.dest)) return false;
        return true;
}
//----------------------------------------
bool TNLLNetEntity::isSameAddr(IPhost addr1,IPhost addr2)
{
        unsigned char p[sizeof(IPhost)],q[sizeof(IPhost)];
        int j;
        memset(p,0,sizeof(IPhost));
        memset(q,0,sizeof(IPhost));
        memcpy(p,&addr1,sizeof(IPhost));
        memcpy(q,&addr2,sizeof(IPhost));
        for(int j=0;j<4;j++)
                if(p[j]!=q[j])
                        return false;
        return true;
}
//----------------------------------------

