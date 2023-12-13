//---------------------------------------------------------------------------

#include <vcl.h>
#pragma hdrstop
//---------------------------------------------------------------------------
USEFORM("SendDlg.cpp", SendForm);
USEFORM("about.cpp", AboutBox);
USEFORM("ChildWin.cpp", MDIChild);
USEFORM("Main.cpp", MainForm);
USEFORM("NLLSendDlg.cpp", NLLSendForm);
USEFORM("SetlocalDlg.cpp", SetLocalForm);
USEFORM("SetrouteDlg.cpp", SetRouteForm);
USEFORM("SetErrordlg.cpp", ErrorForm);
//---------------------------------------------------------------------------
WINAPI WinMain(HINSTANCE, HINSTANCE, LPSTR, int)
{
        try
        {
                 Application->Initialize();
                 Application->CreateForm(__classid(TMainForm), &MainForm);
                 Application->CreateForm(__classid(TSendForm), &SendForm);
                 Application->CreateForm(__classid(TAboutBox), &AboutBox);
                 Application->CreateForm(__classid(TNLLSendForm), &NLLSendForm);
                 Application->CreateForm(__classid(TSetLocalForm), &SetLocalForm);
                 Application->CreateForm(__classid(TSetRouteForm), &SetRouteForm);
                 Application->CreateForm(__classid(TErrorForm), &ErrorForm);
                 Application->Run();
        }
        catch (Exception &exception)
        {
                 Application->ShowException(&exception);
        }
        catch (...)
        {
                 try
                 {
                         throw Exception("");
                 }
                 catch (Exception &exception)
                 {
                         Application->ShowException(&exception);
                 }
        }
        return 0;
}
//---------------------------------------------------------------------------
