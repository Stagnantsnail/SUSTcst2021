//---------------------------------------------------------------------------
#include <vcl.h>
#pragma hdrstop

#include <memory>
#include <stdio.h>
#include "Main.h"
#include "About.h"
#include "SetDlg.h"
#include "SendDlg.h"
#include "SetErrordlg.h"
#include "NLLSendDlg.h"
#include "SetrouteDlg.h"
#include "SetlocalDlg.h"

#include "..\include\Phlsap.h"
#include "..\include\dllEntity.h"
//#include "..\include\NllEntity.h"

#include "SetErrordlg.h"
//---------------------------------------------------------------------------
#pragma resource "*.dfm"
TMainForm *MainForm;

//---------------------------------------------------------------------------
__fastcall TMainForm::TMainForm(TComponent *Owner)
	: TForm(Owner)
{
        for (int i = 0; i < 4; i++)
        {
                m_PhlCom[i].setPort(&m_Ports[i]);
                m_Dll[i].setPhl(&m_PhlCom[i]);
                m_Nll.setDll(&m_Dll[i],i);
                }
}

//---------------------------------------------------------------------------
void __fastcall TMainForm::HelpAbout1Execute(TObject *Sender)
{
	AboutBox->ShowModal();
}
//---------------------------------------------------------------------------

void __fastcall TMainForm::OnCommunication(TMessage Message)
{//直接通过消息结构传递参数
        int n_port=Message.LParam;
        m_PhlCom[n_port-1].Receivedata();
}

//----------------------------------------------------------------------------
void TMainForm::NewBytesReceived(char nChar,int n_port)
{
    int lines;
    AnsiString str;
    int length;

    lines=RXChild->Memo1->Lines->Count;
    str=RXChild->Memo1->Lines->Strings[lines-1];
    length=str.Length();

    switch(nChar)
	{
	case 13:			// Enter
                RXChild->Memo1->Lines->Add("");
		break;
	case 8:				// Backspace
               if (length>0){
                    str.Delete(length,1);
                    RXChild->Memo1->Lines->Delete(lines-1);
                    RXChild->Memo1->Lines->Add(str);
                    }
               else if (lines>0)
               {
                    RXChild->Memo1->Lines->Delete(lines-1);
                }
		break;
	default:
                {   str+=nChar;
                    RXChild->Memo1->Lines->Delete(lines-1);
                    RXChild->Memo1->Lines->Add(str);
        	break;
        }
     }
}

//---------------------------------------------------------------------------
void __fastcall TMainForm::FormActivate(TObject *Sender)
{      //Initialize
      bool result[MAX_PORTS];
      for(int i=MAX_PORTS-1;i>=0 ; i--){
           result[i]=false;
           if (!m_Ports[i].GetConnected())
		if (m_Ports[i].InitPort(this, i+1, 9600))
        	{
                        result[i]=true;
                	m_Ports[i].StartMonitoring();
                        }
           }
      RXChild = new TMDIChild(Application);
      RXChild->Caption = "接收窗口";
      RXChild->Memo1->ReadOnly=true;
      TXChild = new TMDIChild(Application);
      TXChild->Caption = "发送窗口";
      TileMode = tbVertical;
      Tile();
      InitializeCriticalSection(&m_csCommunicationSync);
      m_MainThread=StartMonitor();    //启动监视线程,发送和接收帧
      OutTimer->Interval=DELTA;
      if (!OutTimer->Enabled)         //启动定时器
             OutTimer->Enabled=true;
}

//---------------------------------------------------------------------------
void __fastcall TMainForm::FormClose(TObject *Sender, TCloseAction &Action)
{
        for (int i=0;i<MAX_PORTS;i++)
                if (m_Ports[i].GetConnected())
        	        m_Ports[i].CloseCommPort();
        TXChild->Close();
        RXChild->Close();
        StopMonitor();
        Action=caFree;
}
//---------------------------------------------------------------------------

void __fastcall TMainForm::FormResize(TObject *Sender)
{
        TileMode = tbVertical;
        Tile();
}

//---------------------------------------------------------------------------
void __fastcall TMainForm::NLLSendClick(TObject *Sender)
{
        IPhost dest,source;
        char *buf;
        int len;
        NLLSendForm->Data->Text="";
        
//        NLLSendForm->Memo1->Lines->LoadFromFile("D:\\nllentity.cpp");
//        NLLSendForm->Memo1->Lines->LoadFromFile("D:\\about.h");
        if ( NLLSendForm->ShowModal()==mrOk)
        {
                //取目标主机地址
                memcpy(&dest,HostAddr->Text.c_str(),sizeof(IPhost));
                source=m_Nll.getlocalhost();
                //发送

                if(NLLSendForm->Memo1->Lines->Text.Length()<=0){
                        len=sizeof(IPhost)+NLLSendForm->Data->Text.Length();
                        buf=new char [len];
                        memcpy(buf,&source,sizeof(IPhost));
                        memcpy(&buf[sizeof(IPhost)],NLLSendForm->Data->Text.c_str(),len-sizeof(IPhost));
                        m_Nll.senddata(buf,dest,len);
                        }
                else {
                        len=sizeof(IPhost)+NLLSendForm->Memo1->Lines->Text.Length();
                        buf=new char [len];
                        memcpy(buf,&source,sizeof(IPhost));
                        memcpy(&buf[sizeof(IPhost)],NLLSendForm->Memo1->Lines->Text.c_str(),len-sizeof(IPhost));
                        m_Nll.senddata(buf,dest,len);
                }
                delete []buf;
        }
}
//---------------------------------------------------------------------------
DWORD _stdcall TMainForm::MainThread(LPVOID pParam)
//监视PhlSAP消息队列的线程
{
	TMainForm *pMain = (TMainForm*)pParam;
        // 取创建者对象指针
        int n_port;

        // 开始无穷循环,直到线程被终止.
	for (;;)
	{   //在不同的实验中,需修改以下所监视的对象 ,通知相关的SAP
            for (n_port=0;n_port<4;n_port++)
            {

            if (!pMain->m_PhlCom[n_port].m_phlSAP->isUpEmpty())
            {   //PHL队列中有数据,通知主程序接收并处理数据
                pMain->m_Dll[n_port].Receivedata();
                }
             if (!pMain->m_Dll[n_port].m_dllSAP->isUpEmpty())
                {       //DDL上行数据队列非空,数据到达NLL,接收一个分组
//pMain->DisplayDllFrame(n_port);
                        pMain->m_Nll.Receivedata(n_port);
                }
             //NLL下行队列非空,发送存储的分组
            //DLL下行队列非空,发送存储的帧
            if(!pMain->m_Dll[n_port].m_dllSAP->isDownEmpty())
                     pMain->m_Dll[n_port].SendToPhl();
//                        pMain->m_Dll[n_port].ReceiveFromNll();
            if(!pMain->m_Nll.m_nllSAP->isDownEmpty())
                     pMain->m_Nll.ReceiveFromHll();

            if(!pMain->m_Nll.m_nllSAP->isUpEmpty())
//                pMain->DispPacket();    //显示分组
                pMain->DispMessage();    //显示分组

        }//end for
    }//end for(;;)
}

//---------------------------------------------------------------------------
HANDLE TMainForm::StartMonitor()
{
	DWORD lpThreadId;
	m_MainThread =CreateThread(NULL,
		0,
		MainThread,
		this,
		0,
		&lpThreadId);
        return m_MainThread;
}

void TMainForm::StopMonitor()
{
       if (!m_MainThread==NULL)
                   TerminateThread(m_MainThread,100);
}
//---------------------------------------------------------------------------

void __fastcall TMainForm::OutTimerTimer(TObject *Sender)
{
        for(int i=0;i<MAX_PORTS;i++)
                for(int j=0;j<LIMITWIN;j++)
                        if (m_Dll[i].timeout[j].bTiming)
                                if (m_Dll[i].timeout[j].iCurrentTime>0)//时间没有到
                                        m_Dll[i].timeout[j].iCurrentTime-=DELTA;
                               else
                                       if (m_Dll[i].timeout[j].iCurrentTime<=0)//时间到需要重发
                                       //从发送队列中读取一帧(该帧还保留在队列中)
                                                m_Dll[i].repeatSend(j);

                                        else
                                            m_Dll[i].timeout[j].iCurrentTime=-DELTA;
}

//---------------------------------------------------------------------------
void TMainForm::DisplayDllFrame(int n_port)
{     //显示一帧,信息之外的帧首尾部转换为对应的字符,以便显示
      int iLength,iPrimitive;
      TNetMSG *mymsg;
      unsigned char *cpParameter;
      unsigned char cDispString[1024],*ptr;
      ptr=cDispString;

      mymsg=&(m_Dll[n_port].m_dllSAP->getUp());
      iPrimitive=mymsg->iPrimitive;
      if (!iPrimitive==TNetMSG::DATA_INDICATE)
      {
        delete  mymsg;
        return;
        }
      iLength=mymsg->iLength;
      cpParameter=new char[iLength];
      memcpy(cpParameter,mymsg->cpParameter,iLength);
      Frame frm;
      frm.info= new unsigned char[cpParameter[1]];
      BufferToFrame(cpParameter,frm);
      //显示DLL字符流,DLL帧的起始标志,类型,发送帧号,
      //接收帧号,CHS转换为比特显示标志
      //格式:<cFlag,iFlength,kind,seq,ack,info,cFcs>
      char Bits[8];

      //帧首部转换为对应的字符
      toBits(frm.cFlag, Bits);
      *ptr++='<';
      memcpy(ptr,Bits,8);       ptr+=8; *ptr++=',';

      toBits(frm.iFlength, Bits);
      memcpy(ptr,Bits,8);       ptr+=8; *ptr++=',';

      switch (frm.kind){
        case ACK:
           memcpy(Bits,"ACK",3);
           Bits[3]='\0';
           break;
        case REQ:
           memcpy(Bits,"REQ",3);
           Bits[3]='\0';
           break;
        case DATA:
           memcpy(Bits,"DATA",4);
           Bits[4]='\0';
           break;
       }
      memcpy(ptr,Bits,strlen(Bits));ptr+=strlen(Bits);
      *ptr++=',';

      *ptr++=0x30+frm.seq;      *ptr++=',';
      *ptr++=0x30+frm.ack;      *ptr++=',';
      *ptr++='"';

        //数据部分info
      for (int i=0;i<frm.iFlength;i++)
        switch (frm.info[i])
        {
                case 0x0d:
                        *ptr++='\\'; *ptr++='n';
                        break;
                case 0x0A:
                        *ptr++='\\'; *ptr++='r';
                        break;
                case '\t':
                        *ptr++='\\'; *ptr++='t';
                        break;
                default :
                        *ptr++=frm.info[i];
                 }

      *ptr++='"';      *ptr++=',';
      //帧尾部转换为对应的字符
      toBits(frm.cFcs, Bits);
      memcpy(ptr,Bits,8);ptr+=8;

      *ptr++='>'; *ptr++='\r';      *ptr++='\0';
      ptr=cDispString;
      while(*ptr)       //送接收,显示
          NewBytesReceived(*ptr++,n_port+1);

      delete mymsg;
      delete cpParameter;
}

//---------------------------------------------------------------------------
void __fastcall TMainForm::SetErrorClick(TObject *Sender)
{
        int iError;
        if ( ErrorForm->ShowModal()==mrOk)
                try{
                        iError=StrToInt(ErrorForm->Edit1->Text);
                        for(int i=0;i<MAX_PORTS;i++)
                                m_PhlCom[i].setErrorRate(iError);
                }
                catch (Exception &exception)
                {
                }
}

//---------------------------------------------------------------------------
void __fastcall TMainForm::SetRouteClick(TObject *Sender)
{
        if (SetRouteForm->ShowModal()==mrOk)
                m_Nll.readroute();
}

//---------------------------------------------------------------------------
void __fastcall TMainForm::SetLocalClick(TObject *Sender)
{
        if (SetLocalForm->ShowModal()==mrOk)
                m_Nll.setlocaladdr();
}

//---------------------------------------------------------------------------
void TMainForm::DispPacket()
{
      int iLength,iPrimitive;
      TNetMSG *mymsg;

      if (m_Nll.m_nllSAP->isUpEmpty())
        return;
      mymsg=&(m_Nll.m_nllSAP->getUp());
      iPrimitive=mymsg->iPrimitive;
      if (!iPrimitive==TNetMSG::DATA_INDICATE)
      {
        delete  mymsg;
        return;
        }
      iLength=mymsg->iLength;

      char *cDispString,*ptr;
      cDispString=new char[iLength];
      memset(cDispString,0,iLength);
      ptr=cDispString;

      TPacket pkt;
      memcpy(&pkt,mymsg->cpParameter,sizeof(TIPheader));
      memcpy(ptr,"<From:",6);ptr+=6;
      memcpy(ptr,&pkt.IpHdr.source,4);

      int i=0;
      while ((*ptr!='\0')&&i<4)
            {    i++; ptr++;}            //去除地址中后部的空字符'\0'

      *ptr++='>';

        //数据部分info
      memcpy(ptr,&mymsg->cpParameter[sizeof(TIPheader)],iLength-sizeof(TIPheader));

      ptr=ptr+iLength-sizeof(TIPheader);
      *ptr++='\r';
      *ptr++='\n';

      ptr=cDispString;
      while(*ptr)       //送接收,显示
          NewBytesReceived(*ptr++,1);

      delete mymsg;
      delete cDispString;
}

void TMainForm::DispMessage()
{
      TNetMSG *mymsg;
      char *ptr,szPrompt[15];
//      static j=0;
      if (m_Nll.m_nllSAP->isUpEmpty())
                return;
      mymsg=&(m_Nll.m_nllSAP->getUp());
      //送接收,显示
      ptr=new char [mymsg->iLength];
      memset(szPrompt,0,5);
      memcpy(szPrompt,mymsg->cpParameter,sizeof(IPhost));

      sprintf(ptr,"From:%s",szPrompt);
      RXChild->Memo1->Lines->Add(ptr);

      memcpy(ptr,&mymsg->cpParameter[sizeof(IPhost)],
                mymsg->iLength-sizeof(IPhost));
      ptr[mymsg->iLength-sizeof(IPhost)]='\0';
      RXChild->Memo1->Lines->Add(ptr);
      delete []ptr;
      delete mymsg;
      return;
/*      for(int i=0;i<strlen(PromptInfo);i++)
          NewBytesReceived(PromptInfo[i],1);
      for(int i=0; i<strlen(chr);i++)
          NewBytesReceived(chr[i],1);
      NewBytesReceived('>',1);


      for(int i=0;i<mymsg->iLength;i++)
          NewBytesReceived(mymsg->cpParameter[i],1);
      NewBytesReceived(0x0d,1);
      NewBytesReceived(0x0a,1);
*/     
}

