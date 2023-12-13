/****************************************
 *	文件名：	phlsap.h 	*
 *	最后修改日期：	11/17/2003      *
 ****************************************/

#ifndef	__PHLSAP_H__
#define __PHLSAP_H__

#ifndef __SAP_H__
	#include "..\include\sap.h"
#endif

class TPHLNetSAP:public TNetSAP		// 物理层SAP
{
	// 声明友员，物理层实体和数据链路层实体需要访问使用原语名称及类型枚举
	friend class TPHLNetEntity;
	friend class TDLLNetEntity;
private:
	// 枚举方式定义物理层服务原语名称及类型
	enum {DATA_REQUEST,DATA_INDICATE,EXCEPTION_INDICATE};
public:


};

#endif