//----------------------------------------------------------------------------
#ifndef SetRouteH
#define SetRouteH
//----------------------------------------------------------------------------
#include <vcl\ExtCtrls.hpp>
#include <vcl\Buttons.hpp>
#include <vcl\StdCtrls.hpp>
#include <vcl\Controls.hpp>
#include <vcl\Forms.hpp>
#include <vcl\Graphics.hpp>
#include <vcl\Classes.hpp>
#include <vcl\SysUtils.hpp>
#include <vcl\Windows.hpp>
#include <vcl\System.hpp>
//----------------------------------------------------------------------------
class TSetRouteForm : public TForm
{
__published:
	TButton *OKBtn;
	TButton *CancelBtn;
	TBevel *Bevel1;
        TMemo *Memo1;
        void __fastcall OKBtnClick(TObject *Sender);
private:
public:
	virtual __fastcall TSetRouteForm(TComponent* AOwner);
};
//----------------------------------------------------------------------------
extern PACKAGE TSetRouteForm *SetRouteForm;
//----------------------------------------------------------------------------
#endif    
