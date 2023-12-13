//---------------------------------------------------------------------------


#pragma hdrstop

#include "..\include\FtpClass.h"
#include "..\include\NllEntity.h"

//---------------------------------------------------------------------------

#pragma package(smart_init)


void TFTPClient::setNll(TNLLNetEntity *mll)
{
        m_Nll=mll;
}



bool TFTPServer::Accept()
{
        char *cpParameter;
        SOCKET_INF s;
//                TPacket pkt;
        while (!(nStatus==0))
           {
                TNetMSG *mymsg;
                mymsg=m_Nll->getNLLMsg();
                if(mymsg==NULL) continue;
                {
                        memcpy(&socket,mymsg->cpParameter,mymsg->iLength);
                        delete mymsg;

//                memcpy(&pkt,mymsg->cpParameter,mymsg->iLength);
//                memcpy(&socket,&pkt.Info,pkt.IpHdr.Dlen);

                        if (socket.iPrimitive==CONNECT)
                        {   //连接请求
                                nStatus=0;
                                socket.nStatus=0;
                        }
//                delete cpParameter;

      }
    }
        return true;

}

void TFTPServer::setNll(TNLLNetEntity *mll)
{
        m_Nll=mll;
}

bool TFTPClient::Connect(char*szHostAddr)
{
        IPhost dest,source;
        int iLength,iPrimitive;

              //发送
                iLength=sizeof (socket);
                unsigned char *buf=new char[iLength];
                source=m_Nll->getlocalhost();
                memcpy(&socket.dest,szHostAddr,sizeof(IPhost));
                memcpy(&socket.source,&source,sizeof(IPhost));
                memcpy(&socket.buffSend,"Hello!hi",8);
                socket.iPrimitive=CONNECT;
                memcpy(buf,&socket,sizeof (socket));
                TNetMSG *m_Nllmsg =new TNetMSG(CONNECT,iLength,buf);
                m_Nll->m_nllSAP->putDown(m_Nllmsg);
//                m_Nll->senddata(buf,dest,len);
                //实际环境要修改,端口号根据目标主机地址选择,数据发送到nllSAP
        return true;

}

bool TFTPServer::WelcomeInfo()
{
	char* szWelcomeInfo = {"220 欢迎您登录到 FtpServer...\r\n"};
        int iLength,iPrimitive;
             //发送
                iLength=sizeof (socket);
                unsigned char *buf=new char[iLength+strlen(szWelcomeInfo)];
                memcpy(buf,&socket,sizeof (socket));
                memcpy(buf,szWelcomeInfo,sizeof (socket));

                TNetMSG *m_Nllmsg =new TNetMSG(CONNECT,iLength,buf);
                m_Nll->m_nllSAP->putDown(m_Nllmsg);
	// 刚进来，还没连接，故设置初始状态为false
	g_bLoggedIn = false;
	return true;
}

