/****************************************
 *	文件名：	Basclass.cpp	*
 *	最后修改日期：	11/22/2003	*
 ****************************************/

#include "..\include\BasClass.h"


bool TNList::Add( TNObject & NetObj)
// 把指定对象加入到列表中
// 调用参数：NetObj是要加入对象的引用
// 成功返回true,否则false
{
    if (NListOBJ->Count>=MaxElementCount) //Too many elements
        return false ;
    else
        if (NListOBJ->Count>=NListOBJ->Capacity)
                NListOBJ->Capacity=NListOBJ->Count+1;
                NListOBJ->Add(new ( TNObject));
    NListOBJ->Items[NListOBJ->Count-1]= & NetObj;
    return true;
}

void TNList::Delete( int index)
// 把指定对象从列表中中删除
// 调用参数：index是要删除的对象的索引
{
    if ((NListOBJ->Count>0)&&(index < NListOBJ->Count))
    {
        NListOBJ->Delete(index);
//        NListOBJ->Capacity=NListOBJ->Count-1;
        }
}

void TNList::purge()
// 清空队列
{
    while (NListOBJ->Count)
        Delete(0);
    NListOBJ->Capacity=0;
}

TNObject & TNList::get(int index)
// 从列表中取一个指定对象并删除之
// 调用参数：index是要取的对象的索引,index=0,取第一个
{
        TNObject *temp= new TNObject ;
        temp=(TNObject *) NListOBJ->Items[index];
        Delete(index);
        return *temp;
}

TNObject & TNList::read(int index)
// 从列表中读取一个指定对象
// 调用参数：index是要取的对象的索引,index=0,取第一个
{
        TNObject *temp= new TNObject ;
        temp=(TNObject *) NListOBJ->Items[index];
        return *temp;
}

bool TNList::isFull()
{       return  NListOBJ->Count==MaxElementCount?true:false;
        }

bool TNList::isEmpty()
{       return  NListOBJ->Count==0?true:false;
    }

int  TNList::Count()
{
        return  NListOBJ->Count;
}
