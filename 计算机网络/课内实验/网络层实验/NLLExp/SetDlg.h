//---------------------------------------------------------------------------

#ifndef SetDlgH
#define SetDlgH
//---------------------------------------------------------------------------
#include <Classes.hpp>
#include <Controls.hpp>
#include <StdCtrls.hpp>
#include <Forms.hpp>
//---------------------------------------------------------------------------
class TSetPortDlg : public TForm
{
__published:	// IDE-managed Components
        TLabel *Label1;
        TLabel *Label2;
        TLabel *Label3;
        TLabel *Label4;
        TLabel *Label5;
        TComboBox *strPort;
        TComboBox *strBaudRate;
        TComboBox *strParity;
        TComboBox *strDataBits;
        TButton *Button1;
        TComboBox *strStopBits;
        TButton *Button2;
private:	// User declarations
public:		// User declarations
        __fastcall TSetPortDlg(TComponent* Owner);
        __fastcall TSetPortDlg(TComponent* Owner, DCB dcb);
        TSetPortDlg(DCB dcb);
};
//---------------------------------------------------------------------------
extern PACKAGE TSetPortDlg *SetPortDlg;
//---------------------------------------------------------------------------
#endif
