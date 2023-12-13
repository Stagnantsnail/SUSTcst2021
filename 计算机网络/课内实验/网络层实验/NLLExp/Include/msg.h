/****************************************
 *	文件名：	msg.h	        *
 *	最后修改日期：	11/17/2003	*
 ****************************************/


#ifndef __MSG_H__
#define __MSG_H__

#include <memory.h>


class TNetMSG	:public TNObject       // 服务原语消息类
{
public:
	unsigned int iPrimitive;	// 原语消息名称及类型标识
	int iLength;			// 原语参数长度
	unsigned char *cpParameter;		// 指向参数的指针
	// 定义服务原语名称--枚举方式定义
	enum {DATA_REQUEST,DATA_INDICATE,EXCEPTION_INDICATE};

	// 构造时指定原语名称、类型、参数长度、参数
	TNetMSG(int p,int l=0,unsigned char *c=0)
	{
		iPrimitive=p;
		iLength=l;
		if(l)
		{
			cpParameter=new  unsigned char[l];
			memcpy(cpParameter,c,l);
		}
	}
	// 析构时释放参数占据的空间
	~TNetMSG() { if(iLength) delete cpParameter; }
};

#endif __MSG_H__


