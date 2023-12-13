/******************************************
 * 文件名：	DataLink.cs               *
 * 文件描述:   数据链路层实体类定义。          *
 * 最后修改日期：	9/18/2008                 *
 * Copy Right:苏州科技学院 Embedded  LAB.   *
 *****************************************/

using System;
using System.Collections;
using System.Text;
using System.Timers;

using NetProject;

namespace NetProject
{
	/// <summary>
	/// DataLink 的摘要说明。
    /// 本实体通过Entry接口类的实现，实现了停止等待协议，外部对象
    /// 通过setPHL()方法设置与之相连接的物理层体，通过Run()方法处理
    /// 协议，通过实体中的数据链路层服务访问点DataLinkSap发送或接收
    /// 数据。相应地协议提供了Send()和Receive()方法为它的高层提供服务。
	/// </summary>
    public class DataLink:Entry 
	{
        private Physical PHL = null;                        //与数据链路层连接的物理层对象
        private SAP DataLinkSap = null;                  //数据链路层SAP
        
        //超时定时器,System.Windows.Forms.Timer类有很多问题，不要使用它。
        private System.Timers.Timer myTimer = null;

        private static byte[] sendBufferArrayByte = null;      //当前发送缓冲区(当前发送帧的副本，字节序列)
        private static byte[] recvBuffer = new byte[Frame.FRAME_BUFSIZE];     //DataLink接收缓冲区
	    private static Frame.FRAME recvFrameBuffer;	        //当前正在接收的帧

        private static byte VS;                //发送状态变量
        private static byte VR;                //接收状态变量
        private static bool bCanSend;      //可否发送新帧标志
        private bool m_bReceiving;                 //缓冲区当前接收状态标志,true--正在接收新的一帧
        private int iCurrentFrameLength;          //当前帧已接收的字节数
        private int iRepeatCount;                     //当前帧已重发的次数。
        private const int REPEAT_COUNT = 16;
 
        /// <summary>
        /// 构造函数，初始化实例变量、协议状态变量、DataLinkSAP、
        /// 超时定时器等。
        /// </summary>
		public DataLink()
		{
			DataLinkSap = new SAP();	//数据链路层服务访问点SAP
            //初始化接收与发送状态变量
            VS = VR = 0;
            bCanSend = true;
            m_bReceiving = false;
            iCurrentFrameLength = 0;
            iRepeatCount = 0;
            //创建超时定时器
            myTimer = new System.Timers.Timer();
            // 设置定时时间间隔为3000 ms,其数据根据需要确定。
            myTimer.Interval = 3000;
            //注册定时事件监听器
            myTimer.Elapsed += new ElapsedEventHandler(this.TimerEventProcessor);
 //          myTimer.Enabled = true;         //启动定时器，也可用myTimer.Start();
		}

        /// <summary>
        /// 连接物理层
        /// </summary>
        /// <param name="phl">物理层对象</param>
        public void setPHL(Physical phl)
        {
            PHL = phl;
        }

        /// <summary>
        ///  超时事件处理方法
        /// </summary>
        /// <param name="myObject">产生的事件对象</param>
        /// <param name="myEventArgs">事件对象</param>
        private  void TimerEventProcessor(Object myObject,EventArgs myEventArgs)
        {
            // 超时重发当前帧，sendBufferArrayByte为发送缓冲区保存的副本
            if (iRepeatCount <= REPEAT_COUNT)
            {
                SendFrameData(sendBufferArrayByte);
                iRepeatCount++;                                    //重发次数计数
            }
            else
            {
                //重发次数超过规定值，放弃当前帧的发送，报告或发送新的一帧
                //MessageBox.Show("Continue running?", "Timer is running " ,
                //     MessageBoxButtons.YesNo)  ;
                myTimer.Enabled = false;         //关闭定时器,也可用myTimer.Stop();
                bCanSend = true;                    //可以发送新帧,bCanSend为相应标志。
                VS = (byte)(1 - VS);                
                //调整下一帧发送序号,回退一个编号。因每发送一个数据帧，
                //编号均会变化，当前帧没有发送成功，下一帧用原来的编号。
                //详见makeFrame()。
                SendFrame();                          //发送新帧
            }
        }

        /// <summary>
        /// 数据成帧。将byte []msg中的数据，按kind类型封装成帧。
        /// </summary>
        /// <param name="kind">帧类型</param>
        /// <param name="msg">该帧封装的数据</param>
        /// <returns>数据链路层帧</returns>
        private  Frame.FRAME  makeFrame(Frame.frame_kind kind, byte[] msg)
        {
      		Frame.FRAME sendFrameBuffer;	    //当前发送帧

            sendFrameBuffer.cFlag = sendFrameBuffer.cEndFlag = 0x7e;

            sendFrameBuffer.kind = kind;
            sendFrameBuffer.seq = VS;
            if(sendFrameBuffer.kind==Frame.frame_kind.DATA)
                    VS = (byte)(1 - VS);    //数据帧修改状态变量
            sendFrameBuffer.ack = VR;

            if (kind == Frame.frame_kind.DATA)
                sendFrameBuffer.info = msg;        //数据部分
            else if (kind == Frame.frame_kind.ACK)
                sendFrameBuffer.info = Encoding.Unicode.GetBytes("OK");        //编码格式转换
            else
                sendFrameBuffer.info = Encoding.Unicode.GetBytes("NO");        //编码格式转换

            sendFrameBuffer.iFlength = (byte)sendFrameBuffer.info.Length;
	        //校验字段，仅校验数据部分
	        sendFrameBuffer.cFcs = 
                makeCheckSum(sendFrameBuffer.info,sendFrameBuffer.iFlength);

            return sendFrameBuffer;
        }

        /// <summary>
 	    ///协议处理
        ///(1)从物理层SAP上行队里取出物理层数据，组装成一帧，
        ///    拆分该帧，根据该帧类型是数据、ACK或NAK帧，作出相应处理。
        ///(2)从高层（数据链路层SAP下行队列）取出数据，成帧，发送到
        ///    物理层。
        /// </summary>
		public void  Run()
		{
            byte ch;
            byte [] buff;

            //当PHL.PhySap上行队列非空时，
            //从PHL.PhySap　中取一个队首元素，对该元素中的每一个字节进行如下处理：
            //1　是一帧的开始?  开始接收一新的处理，继续接收下一字节。
            //2　是中间的某一字节？保存该字节，继续接收下一字节。
            //3　是最后一个字节？处理一帧，该帧是：
            //  3.1  收到确认帧，关闭定时器　　myTimer.Stop()或myTimer.Enabled=false;
            //  3.2  收到正确的一帧数据帧，保存数据，发送确认帧。
            //  3.3  帧编号不正确，丢弃并发送确认帧。
            //  3.4  其他情况：如帧长超过规定长度、校验错等，丢弃，发送否认帧。。
            //4  其他情况，停止接收。

            while ((buff=PHL.Receive())!=null)     //取出物理层SAP下行队列队首
            {
               int len = 0;
               while (len <buff.Length)
                {
                    ch = buff[len++];
                    //判断收到的数据属于一帧的哪部分,构造帧
                    if (m_bReceiving)  //正在接收一帧数据之中
                    {
                        if (iCurrentFrameLength > Frame.FRAME_BUFSIZE)  //收到的帧长大于最大帧长，出错
                        {
                            m_bReceiving = false;        //停止当前处理
                            if (ch == 0x7e)                  //起始标志，新的一帧开始？
                            {
                                m_bReceiving = true;
                                iCurrentFrameLength = 0;
                                recvBuffer[iCurrentFrameLength++] = ch;
                            }
                        }
                        else
                            if (ch == 0x7e)     //结束标志，一帧接收结束
                            {
                                recvBuffer[iCurrentFrameLength++] = 0x7e;
                                ProcessFrame();   //处理收到的一帧

                                 m_bReceiving = false;
                                  //置正在接收标志为false,准备接收下一帧。
//                                break; //让其他进程获得运行机会。
                            }
                            else
                                if (ch == 0x1b)  //ESC转义符处理
                                {  //取下一字节
                                    ch = buff[len++];
                                    if (ch == (byte)'x')     //0x7e
                                        recvBuffer[iCurrentFrameLength++] = 0x7e;
                                    else if (ch == (byte)'y')      //<ESC>
                                        recvBuffer[iCurrentFrameLength++] = 0x1b;
                                }
                                else
                                    recvBuffer[iCurrentFrameLength++] = ch;
                    }
                    else
                        if (ch == 0x7e) //起始标志
                        {
                            m_bReceiving = true;     
                            //置正在接收标志为true,新的一帧开始。
                            iCurrentFrameLength = 0;
                            recvBuffer[iCurrentFrameLength++] = ch;
                        }
                }
            }
                
            // 从数据链路层SAP下行队列取数据，成帧，发送
            if (!DataLinkSap.DOWNQueueIsEmpty())
            {      //来自高层（网络层）队列中有数据
                SendFrame();                         //取高层数据，发送数据到物理层
            }
		}

        /// <summary>
        ///处理一帧，该帧是：
        ///  1  收到确认帧，关闭定时器。
        ///         (myTimer.Stop()或myTimer.Enabled=false;)
        ///  2  收到正确的一帧数据帧，保存数据，发送确认帧。
        ///  3  帧编号不正确，丢弃并发送确认帧。
        ///  4  其他情况：如帧长超过规定长度、校验错等，丢弃，
        /// 发送否认帧。
        /// </summary>
        private void ProcessFrame()
        {
                Frame.FRAME sendFrameBuffer_Temp;    //发送ACK与NAK的临时帧
                byte[] b=new byte[1];

                //组装成帧
                recvFrameBuffer = ArrayByteToFrame(recvBuffer);
                 //校验字段,求校验和
                if (makeCheckSum(recvFrameBuffer.info, recvFrameBuffer.iFlength) == recvFrameBuffer.cFcs)
                {
                    //接收到正确的一帧
                    switch (recvFrameBuffer.kind)
                    {
                        case Frame.frame_kind.DATA:  //是数据帧
                            {
                                if (recvFrameBuffer.seq == VR)　　//是期待接收的数据帧？
                                {   //是向上传递，否则丢弃。
                                    DataLinkSap.UPQueue.Enqueue(recvFrameBuffer.info);
                                    VR = (byte)(1 - VR);               //修改状态变量
                                } 
                                //构造ACK帧
                                sendFrameBuffer_Temp=makeFrame(Frame.frame_kind.ACK, b);
                                //帧格式转换为字节数组，以便发送并保存副本，为发送作准备。
                                byte[] sendACKBuffer = new byte[sendFrameBuffer_Temp.iFlength + 10];
                                FrameToArrayByte(sendFrameBuffer_Temp, sendACKBuffer);
                                //直接发送ACK帧（不缓存）
                                SendFrameData(sendACKBuffer);  
                                break;
                            }
                        case Frame.frame_kind.ACK:    //是确认帧，可以发送下一帧
                            {
//                             //关闭超时定时器
                                myTimer.Enabled = false;
                                bCanSend = true;            //可以发送新帧
                                SendFrame();                  //发送新帧
                                break;
                            }
                        case Frame.frame_kind.NAK:     //是否认帧，重发当前缓冲区中的帧
                            {
                                SendFrameData(sendBufferArrayByte);
                                break;
                            }
                    }
                }
                else              //如果出错，发送否认帧。
                {                  //构造NAK帧
                    sendFrameBuffer_Temp=makeFrame(Frame.frame_kind.NAK, b);    
                    byte[] sendNAKBuffer = new byte[sendFrameBuffer_Temp.iFlength + 10];
                    FrameToArrayByte(sendFrameBuffer_Temp, sendNAKBuffer);
                    //直接向物理层发送NAK帧（不缓存）
                    SendFrameData(sendNAKBuffer);                           
                }
        }

        /// <summary>
        /// 计算校验字段,采用1的补码算法
        /// </summary>
        /// <param name="buf">参与校验的数据（字节数组）</param>
        /// <param name="len">字节数</param>
        /// <returns>校验值</returns>
		private int makeCheckSum(byte[] buf,int len)     //校验位产生（1的补码）
		{
			int sum=0;
			while(len!=0)
			{
				sum+=buf[1];
				if((sum & 0xffffff00)!=0)
				{
					sum &=0xff;
					sum++;
				}
				len--;
			}
			int s=sum & 0xff;
			return s;
		}

        /// <summary>
        /// 高层调用数据链路层的服务，向下发送数据。
        /// </summary>
        /// <param name="msg">向数据链路层发送的数据</param>
        public void Send(byte [] msg)
        {
             DataLinkSap.DOWNQueue.Enqueue(msg);
        }

        /// <summary>
        /// 发送帧：从高层（发送缓冲区队列）取数据，发送数据到物理
        /// 层（发送一帧）。
        /// </summary>
        private void SendFrame()
        {
            byte[] msg;
            //发送缓冲区队列中有等待发送的帧并允许发送？
            if (bCanSend && !DataLinkSap.DOWNQueueIsEmpty())      
            {   //可以发送一个新帧
                msg = (byte[])DataLinkSap.DOWNQueue.Dequeue();      //取缓冲区队列数据
                Frame.FRAME frm = makeFrame(Frame.frame_kind.DATA, msg);      //成帧
                //创建字节数组的发送缓冲区，以便发送并保存副本，为发送作准备。
                sendBufferArrayByte = new byte[frm.iFlength + 10];
                //帧格式转换为字节数组，送发送缓冲区保存。
                FrameToArrayByte(frm, sendBufferArrayByte);
                //通过SendFrameData()完成实际的发送
                SendFrameData(sendBufferArrayByte);
                //在没有收到确认以前，停止发送新帧
                bCanSend = false;
                //清重发次数计数器
                iRepeatCount = 0;
            }
        }

        /// <summary>
        ///实际发送一帧数据，发送前进行透明传输处理。
        ///    =========        透明传输处理    ============
        ///    使用转义符对帧边界进行转换:字节插入（byte stuffing）
        ///    ESC的ASCII码为0x1B，称为转义符。
        ///
        ///     数据中出现的控制字符	    经字节插入后发送时的字符
        ///             0x7e                   ESC x
        ///             ESC                    ESC y
        ///    ======================================
        /// </summary>
        /// <param name="frm">以字节数组形式存储的发送帧</param>
        private void SendFrameData(byte[] frm)
        {
            int i;
            byte  ESCx,ESCy;
 
            myTimer.Enabled = false;        //关闭定时器
            ESCx = (byte)'x';
            ESCy = (byte)'y';
            //通过临时队列，使用字节插入法进行透明传输处理。
            Queue q = new Queue();    
            //先将即将发送的数据存放到临时队列中。
            for (i = 0; i < frm.Length; i++)
            {
                if ((frm[i] == 0x7e) && (i == 0 || i == frm.Length - 1) || (frm[i] != 0x7e) && (frm[i] != 0x1b))
                    //当前字符是定界符(首尾)？当前字符值不为0x7e 或 0x1b，直接发送该字节
                    q.Enqueue(frm[i]);           //发送一字节
                else
                //字节插入处理
                {
                    q.Enqueue(0x1b);            //发送一字节(ESC)
                    if (frm[i] == 0x7e)
                        q.Enqueue(ESCx);        //发送一字节(ESCx)
                    else if (frm[i] == 0x1b)
                        q.Enqueue(ESCy);        //发送一字节(ESCy)
                }
            }
             
            //将队列中保存的数据转换为相应的字节数组
            byte[] f = new byte[q.Count];
            int j = 0;
            //遍历队列元素，转存到数组中
            foreach  (byte x in q)
                     f[j++] = x;

            //送到物理层SAP下行队列，等待发送。
            PHL.Send(f);
            //一帧发送完毕，通知物理层处理SAP上的下行数据
            PHL.Run();                                                 

            if (frm[2] == (byte)Frame.frame_kind.DATA)
            {    //除ACK与NAK帧外，数据帧（DATA）需启动超时计时器重新开始计时
                myTimer.Enabled = true;                         
            }
        }

        /// <summary>
        /// 高层调用数据链路层的服务，从数据链路层接收数据。
        /// 返回值：字节数组。
        /// </summary>
        /// <returns>收到的数据（字节数组）</returns>
        public byte [] Receive()
        {
            byte[] msg = null;
            if (!DataLinkSap.UPQueueIsEmpty())
                msg = (byte[])DataLinkSap.UPQueue.Dequeue();
            return msg;
        }

        /// <summary>
        /// DataLink帧转换为byte数组，为发送作准备。
        /// </summary>
        /// <param name="frm">数据链路层帧</param>
        /// <param name="buffer">存储数据链路层帧的数组</param>
        private void FrameToArrayByte(Frame.FRAME frm, byte[] buffer)
        {
            buffer[0] = frm.cFlag;
            buffer[1] = frm.iFlength;
            buffer[2] = (byte)frm.kind;
            buffer[3] = frm.seq;
            buffer[4] = frm.ack;
            for (int i = 0; i < frm.iFlength; i++)   //info字段处理
                buffer[5 + i] = frm.info[i];
            //CheckSum字段处理
            buffer[5 + frm.iFlength] = (byte)((frm.cFcs & 0xff000000) >>24);
            buffer[6 + frm.iFlength] = (byte)((frm.cFcs & 0x00ff0000) >> 16);
            buffer[7 + frm.iFlength] = (byte)((frm.cFcs & 0x0000ff00) >> 8);
            buffer[8 + frm.iFlength] = (byte)(frm.cFcs & 0x000000ff) ;
            buffer[9 + frm.iFlength] = frm.cEndFlag;    
        }

        /// <summary>
        /// byte数组转换为DataLink帧
        /// </summary>
        /// <param name="buffer">以字节数组形式存储的帧</param>
        /// <returns>数据链路层帧</returns>
        private Frame.FRAME  ArrayByteToFrame(byte[] buffer)
        {
            Frame.FRAME frm ;
            frm.cFlag=buffer[0];        //cFlag字段
            frm.iFlength =buffer[1];   //iFlength字段
            frm.info = new byte[frm.iFlength];    //创建info字段对应的数组
            frm.kind =(Frame.frame_kind)buffer[2] ;   //kind字段
            frm.seq=buffer[3];
            frm.ack=buffer[4];
            for (int i = 0; i < frm.iFlength; i++)           //info字段处理
                 frm.info[i]=buffer[5 + i];
            //计算CheckSum字段
             frm.cFcs = buffer[5 + frm.iFlength] << 24 ;
             frm.cFcs += buffer[6 + frm.iFlength] << 16 ;
             frm.cFcs += buffer[7 + frm.iFlength] << 8 ;
             frm.cFcs += buffer[8 + frm.iFlength];
            frm.cEndFlag = buffer[9 + frm.iFlength];  //cEndFlag字段
            return frm ;
        }
    }
}
