//---------------------------------------------------------------------
#include <vcl.h>
#pragma hdrstop

#include "SetRouteDlg.h"
#include "Main.h"
//---------------------------------------------------------------------
#pragma resource "*.dfm"
TSetRouteForm *SetRouteForm;
//--------------------------------------------------------------------- 
__fastcall TSetRouteForm::TSetRouteForm(TComponent* AOwner)
	: TForm(AOwner)
{
}
//---------------------------------------------------------------------
void __fastcall TSetRouteForm::OKBtnClick(TObject *Sender)
{
        Memo1->Lines->SaveToFile(".\\route_tab.cfg");
        MainForm->m_Nll.purgeroute();
        MainForm->m_Nll.readroute();
}
//---------------------------------------------------------------------------

void __fastcall TSetRouteForm::FormShow(TObject *Sender)
{
        if (FileExists(".\\route_tab.cfg"))
                Memo1->Lines->LoadFromFile(".\\route_tab.cfg");
}
//---------------------------------------------------------------------------

