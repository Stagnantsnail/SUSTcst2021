/****************************************
 *      文件名:Basclass.h               *
 *      抽象基类,列表类说明             *
 *	最后修改日期：	11/15/2003	*
 ****************************************/
#ifndef _BASCLASS_H__
#define _BASCLASS_H__

#include  <Classes.hpp>

class TNObject						// 对象抽象类，是本系统类树的根
{
public:
	virtual ~TNObject() {}
};

class TNList :public TNObject
{
public:
        TNList(int iCount=512)
        {
                NListOBJ =new (TList);
                MaxElementCount=iCount;
                }
        virtual ~TNList()
        {       purge();
               }
        virtual bool    Add( TNObject &);
        virtual void    Delete(int );
        virtual void    purge();
        virtual TNObject   & get(int );
        virtual TNObject   & read(int );
        virtual bool    isFull();
        virtual bool    isEmpty();
        virtual int     Count();
private:
        TList     *     NListOBJ;
        int             MaxElementCount;
};

#endif _BASCLASS_H__
