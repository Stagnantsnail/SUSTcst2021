//---------------------------------------------------------------------------

#include <vcl.h>
#pragma hdrstop

#include "SendDlg.h"
//---------------------------------------------------------------------------
#pragma package(smart_init)
#pragma resource "*.dfm"
TSendForm *SendForm;
//---------------------------------------------------------------------------
__fastcall TSendForm::TSendForm(TComponent* Owner)
        : TForm(Owner)
{
}
//---------------------------------------------------------------------------
void __fastcall TSendForm::FormShow(TObject *Sender)
{
         Edit1->SetFocus();        
}
//---------------------------------------------------------------------------

