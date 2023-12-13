//---------------------------------------------------------------------
#include <vcl.h>
#pragma hdrstop

#include "SetlocalDlg.h"
#include "Main.h"
//---------------------------------------------------------------------
#pragma resource "*.dfm"
TSetLocalForm *SetLocalForm;
//--------------------------------------------------------------------- 
__fastcall TSetLocalForm::TSetLocalForm(TComponent* AOwner)
	: TForm(AOwner)
{
}
//---------------------------------------------------------------------
void __fastcall TSetLocalForm::OKBtnClick(TObject *Sender)
{
        Memo1->Lines->SaveToFile(".\\local.cfg");
        MainForm->m_Nll.purgeroute();
        MainForm->m_Nll.readroute();
}
//---------------------------------------------------------------------------

void __fastcall TSetLocalForm::FormShow(TObject *Sender)
{
        if (FileExists(".\\local.cfg"))
                Memo1->Lines->LoadFromFile(".\\local.cfg");
}
//---------------------------------------------------------------------------

