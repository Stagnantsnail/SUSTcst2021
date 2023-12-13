/****************************************
 *	文件名：	DllEntity.h	*
 *	最后修改日期：	1/18/2004	*
 ****************************************/

#ifndef __DLLENTITY_H_
#define __DLLENTITY_H_

#ifndef __DLLSAP_H__
#include "..\include\DllSap.h"
#endif

#ifndef __PHENTITY_H__
#include  "..\include\PhlEntity.h"
#endif
#ifndef __PHLCOM_H__
#include  "..\include\Phlcom.h"
#endif

#ifndef __ENTITY_H_
	#include "..\include\NetEntity.h"
#endif

#define MAX_PKT  255		// 定义数据链路层的帧最大长度(bytes)
#define LIMITWIN 8              //最大序号(3bit)
#define SWS      4              //发送窗口大小,1--停止-等待协议
#define RWS      1              //接收窗口大小
#define TIMEOUT  600            //定义超时的时间大小(ms)
#define DELTA    5              //时间因子(ms)
#define MAX_REPEAT_COUNT   8              //重发次数

#define WM_DLL_SENDTIMEOUT      WM_USER+24 //数据链路层发送超时到.

typedef unsigned char seq_nr;	        // 发送帧或应答帧(ACK)的序号类型
typedef enum {DATA, REQ, ACK, NAK} frame_kind;	// 帧类型定义

typedef struct{
 	//定义帧格式
	unsigned char cFlag;	    // flag sequence 0x7e
	unsigned char  iFlength;     //frame length(data part)
	frame_kind kind;	    // what kind of a frame is it? */
	seq_nr seq;   		    // send sequence number
	seq_nr ack;   		    // received acknowledgement number
	unsigned char *info; 	    // the network layer packet
	unsigned char cFcs;	    //frame checksum
} Frame;


class TDLLNetEntity:public TPHLNetEntity		// 数据链路层实体类
{
private:
          CRITICAL_SECTION m_csCommunicationSync;

          TPHLComNetEntity   * m_PhlCom;
        //链路状态
          enum {CONNECTING ,CONNECTED ,DISCONNECTING,DISCONNECTED} iStatus;

          //定义接收缓冲区
          unsigned char  ReceiveBuffer[MAX_PKT+10];
          int   iCurrentFrameLength;    //当前帧已接收的字节数
          bool  m_bReceiving;           //缓冲区状态标志,true正在接收
          bool m_bNewFrame;             //是新帧的开始?

          seq_nr LAR,LFS;       //发送最近收到的ACK序号,最近发送的帧
          seq_nr LFR ;          //接收方期待的下一帧的序号
                                //当前窗口大小=(LAR+SWS-1)%LIMITWIN -LFS
          //    0 1 2 3 4 5 6 7 0 1 2 3 4 5 6 7 0
          //    ^       ^
          //   LAR     LFS      当SWS=5时,发送方还可再发送一帧
          //(LAR+SWS)%LIMITWIN >=LFS,则允许发送

public:
       TDLLNetEntity()
       {        //Constructor
                LAR=LFS=0;//初始化发送、接收状态帧序号
                LFR=1;
                m_bNewFrame=m_bReceiving=false;
                iCurrentFrameLength=0;
                iStatus=DISCONNECTED;
                iSend=0;
                m_dllSAP=new (TDLLNetSAP);
                m_phlSAP=new (TPHLNetSAP);
                for(int i=0;i<LIMITWIN;i++)
                        timeout[i].bTiming=false;
                SendBuffer =new TList;
	        InitializeCriticalSection(&m_csCommunicationSync);

                }
       ~TDLLNetEntity()
        {
                delete m_dllSAP;
                delete m_phlSAP ;
                }
//        unsigned char *m_Dllframe;
        TList           *SendBuffer;
        TDLLNetSAP      *m_dllSAP;                      //与链路层相关的物理层SAP
        TPHLNetSAP      *m_phlSAP;                      //数据链层SAP
        int             iSend;          //已发送但没有确认的帧数目
        struct {                        //定义超时计时器
                bool    bTiming;        //正在超时计时?
                int     iCurrentTime;   //剩余时间,初值为TIMEOUT
                int     iRepeatCount;   //重发次数
                }timeout[LIMITWIN];


        void MakeConnect();                             //建立连接
        unsigned char makechsum(unsigned char *,int );	//求帧校验和
        void makeREQframe(Frame &);                     //成帧--请求连接帧
        void makeACKframe(Frame &);                     //成帧--确认帧
        void makeDataframe(Frame &,unsigned char *,int);    //成帧--数据帧

        void SendFrame(Frame &);			// 发送指定帧
        void Receivedata();         // 从缓冲区接收字符
        void ProcessFrame();                            //处理已收到的一帧
        bool canSendFrame();
        void setPhl(TPHLComNetEntity *phl);
        void DisConnect();
        bool isConnecting();
        bool repeatSend(int);           //超时重发
        void SendToPhl();               //向物理层发送数据(实际发送操作)
        void ReceiveACKFrame(seq_nr);   //处理ACK应答帧
        void Run();   
};
void BufferToFrame(unsigned char *,Frame &);    //公用函数,将一帧连续字符序列转换为一帧
void FrameToBuffer(Frame &,unsigned char *);    //公用函数,将一帧转换相应连续的字符序列

void BufferToFrame(unsigned char *,Frame *);    //公用函数,将一帧连续字符序列转换为一帧
void FrameToBuffer(Frame *,unsigned char *);    //公用函数,将一帧转换相应连续的字符序列
void toBits(char c, char *bits);               //公用函数,把指定字符转换成二进制形式表示

//---------------------------------------------------------------------------
#endif
