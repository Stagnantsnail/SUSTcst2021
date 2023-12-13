//---------------------------------------------------------------------
#include <vcl.h>
#pragma hdrstop

#include "SetRoute.h"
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
}
//---------------------------------------------------------------------------

