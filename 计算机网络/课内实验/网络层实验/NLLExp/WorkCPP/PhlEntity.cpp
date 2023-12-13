/****************************************
 *	文件名：	PHLEntity.cpp	*
 *	最后修改日期：	11/22/2003	*
 ****************************************/


#include "..\include\NetEntity.h"
#include "..\include\phlsap.h"
#include "..\include\PhlEntity.h"

//---------------------------------------TNetPHLEntity成员函数
//void TPHLNetEntity::upDataInd(unsigned char c)
// 向上层发出数据指示原语,以字符为单位
// 调用参数：c是数据
//{
//	if(!lUpSAP.isEmpty())
 //	{
//		TPHLNetSAP *sap=(TPHLNetSAP *)&(lUpSAP.get(0));
//		sap->putUp(new TNetMSG(TPHLNetSAP::DATA_INDICATE,1,&c));
//	}
//}

void TPHLNetEntity::setErrorRate(int i)
// 设置误码仿真的出错率
// 调用参数：i是指定的平均错误间隔长度
{
	time_t t;
	srand((unsigned)time(&t));
	iErrorRate=i;
}
