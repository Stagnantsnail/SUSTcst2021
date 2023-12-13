//---------------------------------------------------------------------
#include <vcl.h>
#pragma hdrstop

#include "ChildWin.h"
#include "main.h"

#include "..\include\phlcom.h"
#include "..\include\Phlsap.h"

//--------------------------------------------------------------------- 
#pragma resource "*.dfm"
//--------------------------------------------------------------------- 
__fastcall TMDIChild::TMDIChild(TComponent *Owner)
	: TForm(Owner)
{
}
//--------------------------------------------------------------------- 

void __fastcall TMDIChild::Memo1KeyDown(TObject *Sender, WORD &Key,
      TShiftState Shift)
{
     if (Key==VK_UP||Key==VK_DOWN||Key==VK_LEFT||Key==VK_RIGHT)
        {
                Key=0;
                return;
        }
     if (Shift.Contains(ssCtrl))
        if (Key=='T' )
          //<CTRL>+<T>    将当前窗口中的内容作为一帧发送
        {
                IPhost dest,source;
                //取目标主机地址
                memcpy(&dest,MainForm->HostAddr->Text.c_str(),sizeof(IPhost));
                source=MainForm->m_Nll.getlocalhost();
                //发送
                int len=sizeof(IPhost)+Memo1->Text.Length();
                char *buf=new char [len];
                memcpy(buf,&source,sizeof(IPhost));
                memcpy(&buf[sizeof(IPhost)],Memo1->Text.c_str(),len-sizeof(IPhost));
                MainForm->m_Nll.senddata(buf,dest,len);
                //根据目标主机地址选择,数据发送到nllSAP
                Memo1->Clear();  //清除发送窗口
               }
}
//---------------------------------------------------------------------------


void __fastcall TMDIChild::FormClose(TObject *Sender, TCloseAction &Action)
{
        Action = caFree;        
}
//---------------------------------------------------------------------------


