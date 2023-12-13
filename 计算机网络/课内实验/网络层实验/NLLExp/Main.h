//----------------------------------------------------------------------------
#ifndef MainH
#define MainH

#define NO_SERIALS   1

//----------------------------------------------------------------------------
#include "ChildWin.h"
#include <vcl\ComCtrls.hpp>
#include <vcl\ExtCtrls.hpp>
#include <vcl\Messages.hpp>
#include <vcl\Buttons.hpp>
#include <vcl\Dialogs.hpp>
#include <vcl\StdCtrls.hpp>
#include <vcl\Menus.hpp>
#include <vcl\Controls.hpp>
#include <vcl\Forms.hpp>
#include <vcl\Graphics.hpp>
#include <vcl\Classes.hpp>
#include <vcl\SysUtils.hpp>
#include <vcl\Windows.hpp>
#include <vcl\System.hpp>
#include <ActnList.hpp>
#include <ImgList.hpp>
#include <StdActns.hpp>
#include <ToolWin.hpp>

#include "..\include\SerialPort.h"

#include "..\include\phlcom.h"

#include "..\include\Phlsap.h"
#include "..\include\DllEntity.h"
#include "..\include\NllEntity.h"

#define MAX_PORTS 4
//----------------------------------------------------------------------------
class TMainForm : public TForm
{
__published:
	TMainMenu *MainMenu1;
	TMenuItem *File1;
	TMenuItem *Window1;
	TMenuItem *Help1;
	TMenuItem *FileExitItem;
	TMenuItem *WindowCascadeItem;
	TMenuItem *WindowTileItem;
	TMenuItem *HelpAboutItem;
        TStatusBar *StatusBar;
        TActionList *ActionList1;
        TWindowCascade *WindowCascade1;
        TWindowTileHorizontal *WindowTileHorizontal1;
        TAction *HelpAbout1;
        TWindowTileVertical *WindowTileVertical1;
        TMenuItem *WindowTileItem2;
        TFileExit *FileExit1;
        TMenuItem *N2;
        TMenuItem *NLLSend;
        TTimer *OutTimer;
        TMenuItem *N3;
        TMenuItem *SetError;
        TMenuItem *SetRoute;
        TMenuItem *SetLocal;
        TToolBar *ToolBar1;
        TLabel *Label1;
        TEdit *HostAddr;
        void __fastcall HelpAbout1Execute(TObject *Sender);
        void __fastcall FormActivate(TObject *Sender);
        void __fastcall FormClose(TObject *Sender, TCloseAction &Action);
        void __fastcall FormResize(TObject *Sender);
        void __fastcall NLLSendClick(TObject *Sender);
        void __fastcall OutTimerTimer(TObject *Sender);
        void __fastcall SetErrorClick(TObject *Sender);
        void __fastcall SetRouteClick(TObject *Sender);
        void __fastcall SetLocalClick(TObject *Sender);
private:
        static DWORD _stdcall MainThread(LPVOID pParam);
        CRITICAL_SECTION m_csCommunicationSync;
public:
	virtual __fastcall TMainForm(TComponent *Owner);
        TMDIChild *TXChild,*RXChild;

        void NewBytesReceived(char nChar, int n_port);

        TPHLComNetEntity m_PhlCom[MAX_PORTS];
//        TPHLNetSAP  m_PhlSap[MAX_PORTS];
        HANDLE  m_bPortThread[MAX_PORTS];
        TDLLNetEntity    m_Dll[MAX_PORTS];
        TNLLNetEntity    m_Nll;

        HANDLE  m_MainThread;
        HANDLE  StartMonitor();    //启动监视线程
        void StopMonitor();

        void DisplayDllFrame(int n_port); //按DLL帧格式显示一帧
        void DispPacket();                      //
        void DispMessage();

protected:
        //消息的响应函数
        void __fastcall OnCommunication(TMessage Message);

        //通过以下宏定义实现消息的正确响应
        //定义消息
        BEGIN_MESSAGE_MAP
                MESSAGE_HANDLER(WM_COMM_RXCHAR, TMessage, OnCommunication)
                //串行端口接收到字符消息
        END_MESSAGE_MAP(TForm)
};
extern TMainForm *MainForm;
//----------------------------------------------------------------------------
#endif

