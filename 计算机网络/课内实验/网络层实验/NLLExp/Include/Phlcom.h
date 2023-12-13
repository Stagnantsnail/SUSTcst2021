/****************************************
 *	文件名 phlcom.h                 *
 *	物理层通信类实体                *
 *	最后修改日期：	11/17/2003	*
 ****************************************/

//---------------------------------------------------------------------------

#ifndef __PHLCOM_H__
#define __PHLCOM_H__
//---------------------------------------------------------------------------
#include <Classes.hpp>
#include <String.h>
#ifndef __SAP_H_
	#include "..\include\SAP.h"
#endif

#include "..\include\SerialPort.h"

#ifndef __PHLENTITY_H_
	#include "..\include\PHLEntity.h"
#endif
#define WM_PORT_ARRIVED  WM_USER+20

//---------------------------------------------------------------------------
class TPHLComNetEntity :public TPHLNetEntity
{
private:
//	TSerialPort *port;		// 指向相关COM口通信对象的指针

protected:
        static DWORD _stdcall PhlCommThread(LPVOID pParam);
        //监视PhlSAP消息队列的线程, 通过该线程从物理层访问点队列PhlSAP中获取数据
public:
	TSerialPort *port;		// 指向相关COM口通信对象的指针

        TPHLComNetEntity()
        {
                m_phlSAP=new (TPHLNetSAP);
                }
        TPHLNetSAP *m_phlSAP;              //物理层SAP队列指针

	void setPort(TSerialPort*);	   // 设置COM口通信对象指针
        bool CanSend(){
                return !port->sendBufferFull();
                }
	void Senddata(char c){		// 发送指定字符
	        if (CanSend())
                        port->putChar(c);
                }
	virtual void Receivedata();	// 基类虚函数，接收数据
};


//---------------------------------------------------------------------------
#endif


