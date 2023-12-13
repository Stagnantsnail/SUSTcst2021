/****************************************
 *	文件名：	PHLentity.h	*
 *	最后修改日期：	11/22/2003	*
 ****************************************/

#ifndef __PHENTITY_H__
#define __PHENTITY_H__

#include <time.h>		// time()函数原型
#include <stdlib.h>		// rand()、srand()函数原型

#ifndef __PHSAP_H_
	#include "..\include\phlsap.h"
#endif

#ifndef __ENTITY_H_
	#include "..\include\NetEntity.h"
#endif

class TPHLNetEntity:public TNetEntity		// 物理实体类
{
private:
	int iErrorRate;			// 仿真的误码出错率
public:
	char withError(char c)		// 对指定字符按出错率产生随机错
	{
		if(!iErrorRate) return c;
		if((rand()%iErrorRate)==1) return ~c-1;
		else return c;
	}

	TPHLNetEntity() : iErrorRate(0) {};	// 构造函数
	void setErrorRate(int i);		// 设置仿真的误码出错率

	virtual void Senddata(char) {}		// 发送指定字符，虚函数,可
	virtual void Receivedata() {}  		// 从缓冲区接收字符，可超越
};

#endif
