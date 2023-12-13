/****************************************
 *	文件名：	SAP.cpp	        *
 *	最后修改日期：	11/17/2003	*
 ****************************************/

#include "..\include\sap.h"

//-------------------------------------TNSAP成员函数
void TNetSAP::putDown(TNetMSG *msg)
// 在下行消息队列中加入指定原语消息
// 调用参数：msg是指向指定原语消息的指针
{
        if (lDown.isFull())
                return;
	lDown.Add(*msg);
}

TNetMSG & TNetSAP::getDown()
// 从下行消息队列取出第一个原语消息
// 返回值：  如果队列中有消息返回对第一个消息的引用
{
	return (TNetMSG &) lDown.get(0);
}

TNetMSG & TNetSAP::readDown(int index)
// 从下行消息队列取出指定的一个原语消息
// 返回值：  如果队列中有指定消息返回对该消息的引用
{
	return (TNetMSG &) lDown.read(index);
}
void TNetSAP::DeleteDown(int index)
{
        lDown.Delete(index);
}

void TNetSAP::putUp(TNetMSG *msg)
// 在上行消息队列中加入指定原语消息
// 调用参数：msg是指向指定原语消息的指针
{
        if (lUp.isFull())
                return;
	lUp.Add(*msg);
}

TNetMSG &TNetSAP::getUp()
// 从上行消息队列取出第一个原语消息
// 返回值：  如果队列中有消息返回对第一个消息的引用
{
	return (TNetMSG &) lUp.get(0);
}

TNetMSG & TNetSAP::readUp(int index)
// 从上行消息队列取出指定的一个原语消息
// 返回值：  如果队列中有指定消息返回对该消息的引用
{
	return (TNetMSG &) lUp.read(index);
}

void TNetSAP::DeleteUp(int index)
{
        lUp.Delete(index);
}

bool TNetSAP::isUpEmpty()
{
        if (lUp.isEmpty())
                return true;
        else
                return false;
}

bool TNetSAP::isDownEmpty()
{
       	if (lDown.isEmpty())
                return true;
        else
                return false;
}

int TNetSAP::UpCount()
{
        return lUp.Count();
}

int TNetSAP::DownCount()
{
        return lDown.Count();
}

