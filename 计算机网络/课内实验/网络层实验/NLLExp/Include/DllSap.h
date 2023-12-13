/****************************************
 *	文件名：	DllSap.h 	*
 *	最后修改日期：	1/18/2004	*
 ****************************************/

#ifndef	__DLLSAP_H__
#define __DLLSAP_H__

#ifndef __SAP_H__
	#include "..\include\sap.h"
#endif
#ifndef __SAP_H__
	#include "..\include\sap.h"
#endif

class TDLLNetSAP:public TNetSAP		// 数据链路层SAP
{
	// 声明友员，网络层实体和数据链路层实体需要访问
	friend class TDLLNetEntity;
	friend class TNLLNetEntity;
private:
	// 枚举方式定义链接状态
	enum {CONNECTED,DISCONNECT};
public:


};

#endif
 