/****************************************
 *	文件名：	SAP.h	        *
 *	最后修改日期：	11/17/2003	*
 ****************************************/

#ifndef  __SAP_H__
#define __SAP_H__

#include "..\include\basClass.h"
#include "..\include\msg.h"


class TNetSAP:public TNObject		// 服务访问点（SAP），各层SAP由此派生
{
protected:
	TNList lUp,lDown;		// 定义上行、下行消息队列
public:
	
	void putUp(TNetMSG*);		// 在上行消息队列中追加指定原语消息
	TNetMSG & getUp();		// 从上行消息队列中取出并删除队首消息
        TNetMSG & readUp(int);          // 从上行消息队列中读取指定消息
        void DeleteUp(int);             // 从上行消息队列中删除指定消息
	void putDown(TNetMSG *);	// 在下行消息队列中追加指定原语消息
	TNetMSG & getDown();		// 从下行消息队列中取出并删除队首消息
        TNetMSG & readDown(int);        // 从下行消息队列中读取指定消息
        void DeleteDown(int);           // 从下行消息队列中删除指定消息
        bool isUpEmpty();               // 判断上行消息队列是否空
        bool isDownEmpty();             // 判断下行消息队列是否空
        int UpCount();                  // 上行消息队列中消息数量
        int DownCount();                // 下行消息队列中消息数量
};

#endif  __SAP_H__

