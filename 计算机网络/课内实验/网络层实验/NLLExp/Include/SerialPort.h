/****************************************
 *	文件名：	SerialPort.h    *
 *   Builder C++的串行口类TSerialPort		*
 *	最后修改日期：	11/17/2003	*
 ****************************************/
/*
**	FILENAME			CSerialPort.cpp
**
**	PURPOSE				This class can read, write and watch one serial port.
**						It sends messages to its owner when something happends on the port
**						The class creates a thread for reading and writing so the main
**						program is not blocked.
**
**	CREATION DATE		15-09-1997
**	LAST MODIFICATION	12-11-1997
**
**	AUTHOR				Remon Spekreijse
**
**
*/

#ifndef __SERIALPORT_H__
#define __SERIALPORT_H__ 

#define WM_COMM_BREAK_DETECTED WM_USER+1 // A break was detected on input. 
#define WM_COMM_CTS_DETECTED WM_USER+2 // The CTS (clear-to-sennd) signal changed state. 
#define WM_COMM_DSR_DETECTED WM_USER+3 // The DSR (data-set-reaady) signal changed state. 
#define WM_COMM_ERR_DETECTED WM_USER+4 // A line-status error ooccurred. Line-status errors are CE_FRAME, CE_OVERRUN, and CE_RXPARITY. 

#define WM_COMM_RING_DETECTED WM_USER+5 // A ring indicator was etec ted. 
#define WM_COMM_RLSD_DETECTED WM_USER+6 // The RLSD (receive-lin-signal-detect) signal changed state. 
#define WM_COMM_RXCHAR WM_USER+7        // A character ws received and placed in the input buffer.
#define WM_COMM_RXFLAG_DETECTED WM_USER+8 // The event character was received and placed in the input buffer. 
#define WM_COMM_TXEMPTY_DETECTED WM_USER+9 // The last character in the output buffer was sent. 

#define BUFLEN 512 		   	// 缓冲区长度

#include <vcl.h>

class TSerialPort
{ 
public: 
        // contruction and destruction
        TSerialPort();
        virtual ~TSerialPort();

        // port initialisation
        BOOL InitPort(TForm* pPortOwner, UINT portnr = 1, UINT baud = 38400,
                char parity = 'N', UINT databits = 8, UINT stopsbits = 1,
                DWORD dwCommEvents = EV_RXCHAR | EV_CTS, UINT nBufferSize = 512);

        // start/stop comm watching
        BOOL StartMonitoring();
        BOOL RestartMonitoring();
        BOOL StopMonitoring();

        DWORD GetWriteBufferSize();
        DWORD GetCommEvents();
        DCB   GetDCB();
        // owner window
        TForm* m_pOwner;
        UINT m_nPortNr;

        void WriteToPort(char* string);
        BOOL sendBufferFull();          //判断发送缓冲区是否满
        BOOL receiveBufferEmpty();      //判断接收缓冲区是否满
        void putChar(char);             //向发送缓冲区放置字符
        char getChar();                 //从接收缓冲区取字符
        BOOL GetConnected()
        {
        return m_CommOpen;
            }
        unsigned int GetBaudRate(void);
        void CloseCommPort(void);

protected:
        // protected memberfunctions
        void ProcessErrorMessage(char* ErrorText);
        static DWORD _stdcall CommThread(LPVOID pParam);
        static void ReceiveChar(TSerialPort* port, COMSTAT comstat);
        static void WriteChar(TSerialPort* port);

        // thread
        HANDLE m_HThread;

        // synchronisation objects
        CRITICAL_SECTION m_csCommunicationSync;
        BOOL m_bThreadAlive;

        // handles
        HANDLE m_hShutdownEvent;
        HANDLE m_hComm;
        HANDLE m_hWriteEvent;

        // Event array.
        // One element is used for each event. There are two event handles for each port.
        // A Write event and a receive character event which is located in the overlapped structure (m_ov.hEvent).
        // There is a general shutdown when the port is closed.
        HANDLE m_hEventArray[3];

        // structures
        OVERLAPPED m_ov;
        COMMTIMEOUTS m_CommTimeouts;
        DCB m_dcb;


        // misc
        char* m_szWriteBuffer;
        DWORD m_dwCommEvents;
        DWORD m_nWriteBufferSize;
//        char cSendBuffer[BUFLEN];
        char cReceiveBuffer[BUFLEN];//缓冲区
        char *cpReceiveHead,*cpReceiveTail;
        UINT nSendLength;
        BOOL  m_CommOpen;   //端口状态
};

extern TSerialPort m_Ports[4];

#endif __SERIALPORT_H__



