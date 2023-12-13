/****************************************
 *	文件名：	NllEntity.h	*
 *	最后修改日期：	1/18/2004	*
 ****************************************/
//---------------------------------------------------------------------------
#ifndef __NllENTITY_H_
#define __NllENTITY_H_


#ifndef __DLLENTITY_H_
#include  "..\include\DllEntity.h"
#endif

#ifndef __PHENTITY_H__
#include  "..\include\PhlEntity.h"
#endif
#ifndef __PHLCOM_H__
#include  "..\include\Phlcom.h"
#endif

#ifndef	__NLLSAP_H__
#include  "..\include\NllSap.h"
#endif

#ifndef	__DLLSAP_H__
#include  "..\include\DllSap.h"
#endif

#ifndef __ENTITY_H_
	#include "..\include\NetEntity.h"
#endif
//  #define MTU 16498
#define MTU     MAX_PKT-sizeof(TIPheader)	// 定义数据链路层的帧最大长度(bytes)
                //数据链路帧首部和尾部
#ifndef MAX_PORTS
        #define MAX_PORTS 4     // 定义数据对应链路层最大端口数
#endif

#define IPVERS	(4 << 4)
#define VERS_MASK 0xf0
#define HLEN_MASK 0x0f
#define GET_HLEN(h) ((h)->vers_hlen & HLEN_MASK)
#define GET_VERS(h) ( ((h)->vers_hlen & VERS_MASK) >> 4 )

/* fragment stuff */
#define DONTFRAGMENT  0x4000
#define MOREFRAGMENTS  0x2000
#define FRAGOFFMASK   0x1fff
#define FRAGOFFSET(fragflag)  ((fragflag) & FRAGOFFMASK)
#define COMPLETEPACKET(hdr) (!((hdr).frag & (FRAGOFFMASK | MOREFRAGMENTS)))
#define INFINITE_OFFSET      0xffff

typedef struct {unsigned char cAddr[4];}IPhost;

typedef struct {
    long	protNum;
    IPhost	remote;	/* remote host  */
    IPhost	local;	/* local host	*/
}	ActiveId;

class TIPheader
{      //定义数据报首部格式
public:
  	unsigned char   vers_hlen;	// high 4 bits are version, low 4 are hlen
	unsigned char   type;
	unsigned short	Dlen;           //数据报数据部分长度
	unsigned short  ident;          //数据报标识
	unsigned short  frag;           //分片标识,1-分片，0-不分片
        unsigned short  offset;         //数据报分片偏移量
	unsigned char   TTL;            //生存期
	unsigned char   prot[3];
	unsigned short  checksum;       //校验和
  	IPhost	source;		        // 源主机地址
  	IPhost	dest;		        // 目标主机地址
} ;
typedef struct {unsigned char cData[MTU];}Msg;

class TPacket
 {	//定义数据报格式
public:
        TIPheader       IpHdr;
        Msg             Info;
} ;

//用于识别同一IP 分组的各分段结构，用于组装分组
typedef struct fid{
        IPhost   source;         //源主机地址
        IPhost   dest;           //目标主机地址
        unsigned short    ident;          //IP分组标识
        long int iLength;               //已接收到的数据长度
        unsigned short iCount;  //已接收到的分组数
}FragId;

//包含一个分段的结构
typedef struct fragif{
        unsigned char  frgData[MTU];
        unsigned short iMsgLength;
	unsigned short  frag;           //分片标识,1-分片，0-不分片
        unsigned short  offset;         //数据报分片偏移量
        struct fragif *next;
}FragInfo;

class TRouteItem
 {	//定义路由表
public:
	unsigned char cHostAddr[4];	//主机地址
	char cPort;                     //转发端口
	char cComment[30]; 	        //注释
};

class TNLLNetEntity:public TDLLNetEntity   // 网络层实体类
{
private:
        CRITICAL_SECTION m_csCommunicationSync;
        TDLLNetEntity * m_Dll[MAX_PORTS];
        TRouteItem    * routeTab;        //指向路由表的指针
        int             iRouteEntries;    //路由表项目数
        unsigned short  iIdentify;       //当前IP包的标识
        IPhost          localaddr;
        FragId          frgId;           //用于组装分组
        FragInfo        *frghead;
public:
        TNLLNetSAP      *m_nllSAP;      //与链路层相关的物理层SAP

        TNLLNetEntity()
        {        //Constructor
                m_nllSAP=new (TNLLNetSAP);
                frghead=NULL;
                iRouteEntries=0;
                iIdentify=1;
                frgId.ident=0;  //初始化用于组装分组的标识符
                setlocaladdr();
                readroute() ;
	        InitializeCriticalSection(&m_csCommunicationSync);

                }
        ~TNLLNetEntity()
        {
                delete m_nllSAP;
                }
        virtual void Receivedata(int);                     // 从缓冲区接收字符
        void readroute();
        void setDll(TDLLNetEntity *, int);
        void purgeroute();
        void makePacket(TPacket &,TIPheader &,unsigned char *, int);
        void sendPacket(TPacket & pkg);
        void senddata(unsigned char  *,IPhost & ,int ) ;
        void setlocaladdr();
        int  findroute(IPhost);
        void Run(int);
        IPhost   getlocalhost()
                {    return   localaddr;}
        void ReceiveFromHll();
        TNetMSG * getNLLMsg();
        void Assemble(TPacket);         //组装分组
        bool isSamePKT(TPacket);        //判断是否是同一分组
        bool isSameAddr(IPhost,IPhost);
};

//---------------------------------------------------------------------------
#endif
