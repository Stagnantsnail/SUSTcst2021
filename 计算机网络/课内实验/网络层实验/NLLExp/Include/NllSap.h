/****************************************
 *	文件名：	DllSap.h 	*
 *	最后修改日期：	7/21/1998	*
 ****************************************/

#ifndef	__NLLSAP_H__
#define __NLLSAP_H__

#ifndef __SAP_H__
	#include "..\include\sap.h"
#endif

class TNLLNetSAP:public TNetSAP		// 数据链路层SAP
{
	// 声明友员，网络层实体和数据链路层实体需要访问
	friend class TTLNetEntity;
	friend class TDLLNetEntity;
private:
	// 枚举方式定义链接状态
	enum {CONNECTED,DISCONNECT};
public:


};

#endif

 