/****************************************
 *	文件名：	FTPClass.h*
 *	最后修改日期：	1/18/2004	*
 ****************************************/

//---------------------------------------------------------------------------

#ifndef __FtpClass_H__
#define __FtpClass_H__

#include <string.h>
#include <stdlib.h>
#include <Classes.hpp>

#include "..\include\NllEntity.h"

#define WSA_RECV         0
#define WSA_SEND         1

//#define DATA_BUFSIZE    8192

#define DATA_BUFSIZE    200
#define MAX_NAME_LEN    128
#define MAX_PWD_LEN     128
#define MAX_RESP_LEN    1024
#define MAX_REQ_LEN     256
#define MAX_ADDR_LEN    80

#define FTP_PORT        21     // FTP 控制端口
#define DATA_FTP_PORT   20     // FTP 数据端口
//返回到客户端的代码
#define USER_OK         331
#define LOGGED_IN       230
#define LOGIN_FAILED    530
#define CMD_OK          200
#define OPENING_AMODE   150
#define TRANS_COMPLETE  226
#define CANNOT_FIND     550
#define FTP_QUIT        221
#define CURR_DIR        257
#define DIR_CHANGED     250
#define OS_TYPE         215
#define REPLY_MARKER    504
#define PASSIVE_MODE    227

#define FTP_USER		"toldo"
#define FTP_PASS		"toldo"
#define DEFAULT_HOME_DIR    "C:\\TEMP"

#define MAX_FILE_NUM        255

#define MODE_PORT       0
#define MODE_PASV       1

#define PORT_BIND   1821
#define CONNECT         3000
#define USER            3001
#define PASS            3002
#define NLST            3003

/*可以接受的命令:
	NLST:名称列表命令
	DELE:删除命令
        APPE:
        CDUP:
        CWD:
        MKD:创建目录命令
        RMD:删除目录命令
        PASS:密码命令
        RNTO:重命名为命令
        USER:用户名称命令
        STOR:保存命令
*/

//---------------------------------------------------------------------------
typedef struct {
        IPhost source;  //源主机地址
        IPhost dest;    //目标主机地址
//        CHAR   buffRecv[DATA_BUFSIZE];
        CHAR   buffSend[DATA_BUFSIZE];
        DWORD dwBytesSend;
        DWORD dwBytesRecv;
        int     iPrimitive;
        int   nStatus;
} SOCKET_INF, *LPSOCKET_INF;

typedef struct{
        int     iCommandID;
        char    cParams[128];
        SOCKET_INF      socket;
}FtpCmd_INF;

typedef struct {
	TCHAR    szFileName[MAX_PATH];
	DWORD    dwFileAttributes; 
        FILETIME ftCreationTime;
        FILETIME ftLastAccessTime;
        FILETIME ftLastWriteTime;
        DWORD    nFileSizeHigh;
        DWORD    nFileSizeLow; 
} FILE_INF, *LPFILE_INF;


class TFTPClient
{
public:
	TFTPClient()
                {  nStatus=-1;}
	~TFTPClient(){}
        FtpCmd_INF cmd;
        TNLLNetEntity   *m_Nll;
        int nStatus;
        SOCKET_INF      socket;
        int LoginIn( );
        int SendRes( );
        int RecvReq( );
        int DealCommand( );

        int GetFileList( LPFILE_INF pFI, UINT nArraySize, const char* szPath  );
        char* GetLocalAddress();

	String m_retmsg;
//	CByteArray m_buf;
	String m_strLine;


	BOOL MoveFile(String remotefile, String localfile,BOOL pasv,BOOL get);
	void LogOffServer();
	BOOL LogOnToServer(String hostname,int hostport,String username, String password, String acct, String fwhost,String fwusername, String fwpassword,int fwport,int logontype);
	BOOL FTPcommand(String command);
	BOOL ReadStr();
	BOOL WriteStr(String outputstring);
	BOOL List();
	void ProcessList();
	BOOL GetLine(int& ndx);
        bool Connect(char*);
        void setNll(TNLLNetEntity *);
//        bool Accept();


private:
	int m_fc;
	BOOL ReadStr2();

protected:

};

class TFTPServer
{
public:
	TFTPServer()
                {  nStatus=-1;}
	~TFTPServer(){}
        FtpCmd_INF cmd;
        TNLLNetEntity   *m_Nll;
        int nStatus;
        SOCKET_INF      socket;
        bool    g_bLoggedIn;
        int LoginIn( );
        int SendRes( );
        int RecvReq( );
        int DealCommand( );

        int GetFileList( LPFILE_INF pFI, UINT nArraySize, const char* szPath  );
        char* GetLocalAddress();

	String m_retmsg;
//	CByteArray m_buf;
	String m_strLine;


	BOOL MoveFile(String remotefile, String localfile,BOOL pasv,BOOL get);
	void LogOffServer();
	BOOL LogOnToServer(String hostname,int hostport,String username, String password, String acct, String fwhost,String fwusername, String fwpassword,int fwport,int logontype);
	BOOL FTPcommand(String command);
	BOOL ReadStr();
	BOOL WriteStr(String outputstring);
	BOOL List();
	void ProcessList();
	BOOL GetLine(int& ndx);
        bool Accept();
        void setNll(TNLLNetEntity *);
        bool WelcomeInfo();


private:
	int m_fs;
	BOOL ReadStr2();
	BOOL OpenControlChannel(String serverhost,int serverport);
	void CloseControlChannel();

protected:

};


#endif
