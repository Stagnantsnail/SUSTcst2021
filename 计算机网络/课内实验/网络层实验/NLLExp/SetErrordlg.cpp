//---------------------------------------------------------------------
#include <vcl.h>
#pragma hdrstop

#include "SetErrordlg.h"
//--------------------------------------------------------------------- 
#pragma resource "*.dfm"
TErrorForm *ErrorForm;
//--------------------------------------------------------------------- 
__fastcall TErrorForm::TErrorForm(TComponent* AOwner)
	: TForm(AOwner)
{
}
//---------------------------------------------------------------------
void __fastcall TErrorForm::Edit1KeyPress(TObject *Sender, char &Key)
{
        if (Key<'0' ||Key>'9')
             Key=0;
}
//---------------------------------------------------------------------------

