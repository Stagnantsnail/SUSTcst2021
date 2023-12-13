/****************************************
 *	文件名：	PhlCom.cpp	*
 *	最后修改日期：	1/17/2004	*
 ****************************************/
#pragma hdrstop
#include  <assert>
#include  <stdio>
#include  <vcl.h>

#include "..\include\phlcom.h"
//#include "Main.h"

#pragma package(smart_init)
//---------------------------------------TNetPHLEntityCom成员函数

void TPHLComNetEntity ::setPort(TSerialPort *ptr)
// 设置与物理通信实体相关的COM口通信对象
// 调用参数：ptr是指向相关COM口通信对象的指针
{
	port=ptr;
}

void TPHLComNetEntity ::Receivedata()
// 接收数据
{
	if (!port->receiveBufferEmpty())		// 有可接收字符
	{
		unsigned char c;
		c=port->getChar();			// 获取字符
                TNetMSG *mymsg =new TNetMSG(TNetMSG::DATA_INDICATE,1,&c);
                m_phlSAP->putUp(mymsg);
                ::SendMessage((port->m_pOwner)->Handle, WM_PORT_ARRIVED,
                'd', (LPARAM)port->m_nPortNr-1);
	}
}
//----------------------------------------------------


