//----------------------------------------------------------------------------
#ifndef NLLSendDlgH
#define NLLSendDlgH
//----------------------------------------------------------------------------
#include <vcl\System.hpp>
#include <vcl\Windows.hpp>
#include <vcl\SysUtils.hpp>
#include <vcl\Classes.hpp>
#include <vcl\Graphics.hpp>
#include <vcl\StdCtrls.hpp>
#include <vcl\Forms.hpp>
#include <vcl\Controls.hpp>
#include <vcl\Buttons.hpp>
#include <vcl\ExtCtrls.hpp>
#include <Dialogs.hpp>
//----------------------------------------------------------------------------
class TNLLSendForm : public TForm
{
__published:        
	TButton *OKBtn;
	TButton *CancelBtn;
	TBevel *Bevel1;
        TLabel *Label2;
        TEdit *Data;
        TMemo *Memo1;
        TButton *Button1;
        TOpenDialog *OpenDialog1;
        void __fastcall HostAddrKeyPress(TObject *Sender, char &Key);
        void __fastcall Button1Click(TObject *Sender);
private:
public:
	virtual __fastcall TNLLSendForm(TComponent* AOwner);
};
//----------------------------------------------------------------------------
extern PACKAGE TNLLSendForm *NLLSendForm;
//----------------------------------------------------------------------------
#endif    
