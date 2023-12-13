//---------------------------------------------------------------------
#include <vcl.h>
#pragma hdrstop

#include "NLLSendDlg.h"
//--------------------------------------------------------------------- 
#pragma resource "*.dfm"
TNLLSendForm *NLLSendForm;
//---------------------------------------------------------------------
__fastcall TNLLSendForm::TNLLSendForm(TComponent* AOwner)
	: TForm(AOwner)
{
}
//---------------------------------------------------------------------
void __fastcall TNLLSendForm::HostAddrKeyPress(TObject *Sender, char &Key)
{
        if (Key<'0' ||Key>'9')//确保输入正确--地址是数字序列
             Key=0;
}
//---------------------------------------------------------------------------

void __fastcall TNLLSendForm::Button1Click(TObject *Sender)
{
        if (OpenDialog1->Execute()){
                Memo1->Lines->LoadFromFile(OpenDialog1->FileName);
                Data->Text=OpenDialog1->FileName;
                }
        }
//---------------------------------------------------------------------------

