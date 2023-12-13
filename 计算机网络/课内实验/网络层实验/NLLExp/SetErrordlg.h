//----------------------------------------------------------------------------
#ifndef SetErrordlgH
#define SetErrordlgH
//----------------------------------------------------------------------------
#include <vcl\System.hpp>
#include <vcl\Windows.hpp>
#include <vcl\SysUtils.hpp>
#include <vcl\Classes.hpp>
#include <vcl\Graphics.hpp>
#include <vcl\Forms.hpp>
#include <vcl\Controls.hpp>
#include <vcl\StdCtrls.hpp>
#include <vcl\Buttons.hpp>
#include <vcl\ExtCtrls.hpp>
#include <Mask.hpp>
//----------------------------------------------------------------------------
class TErrorForm : public TForm
{
__published:
	TButton *OKButton;
        TEdit *Edit1;
        void __fastcall Edit1KeyPress(TObject *Sender, char &Key);
private:
public:
	virtual __fastcall TErrorForm(TComponent* AOwner);
};
//----------------------------------------------------------------------------
extern PACKAGE TErrorForm *ErrorForm;
//----------------------------------------------------------------------------
#endif    
