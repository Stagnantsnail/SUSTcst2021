/*****************************************
 *	文件名：	Physical.cs                                 	*
 * 文件描述:   物理层实体类定义。        *
 *	最后修改日期：	9/18/2008	                        *
 *  Copy Right:苏州科技学院 Embedded  LAB.    *
 ****************************************/

using System;
using NetProject;
using System.IO.Ports;

namespace NetProject
{
	/// <summary>
	/// Physical 的摘要说明。
    /// 本实体通过Entry接口类的实现，实现了通过串行口传输字节流数据，
    /// 通过Run()方法处理协议，通过实体中的物理层服务访问点PhySap
    /// 发送或接收数据，相应地协议提供了Send()和Receive()方法为它的
    /// 高层提供服务。
    /// </summary>
	public class Physical : Entry
	{
		private SerialPort port=null;
		private SAP PhySap = null;
        private const int FRAME_BUFSIZE = 256;    //每次收/发的最大数据（字节）

		public Physical(){}

		public Physical(string CommPort)
		{
			//
			// TODO: 在此处添加构造函数逻辑
			//
            try
            {
                port = new SerialPort(CommPort, 9600, Parity.None, 8, StopBits.One);
                // 初始化串行口
//                port.DataReceived += new SerialDataReceivedEventHandler(OnCharReceived);
                //注册事件监听方法

                port.ReadBufferSize = 32;

                PhySap = new SAP();		//定义物理层服务访问点PhySap
            }
            catch (Exception e)
            {
//                MessageBox.Show("错误：" + e.Message);
            } 
		}

		public void Open()
		{
			port.Open();
		}

		public void Close()
		{
			port.Close();
		}

        //高层调用物理层的服务，数据发送到物理层下行队列
        public void Send(byte []buff)
        {
            PhySap.DOWNQueue.Enqueue(buff);
        }

		//实际发送操作，数据送串行口。
        private void SendBytes()
		{
                //取出物理层SAP下行队列队首
                byte[] b = (byte[])PhySap.DOWNQueue.Dequeue();		
                port.Write(b, 0, b.Length);
 //               PhySap.UPQueue.Enqueue(b);                           
            //测试用，不经串行口，直接送上行物理层SAP队列
        }

        //串口数据到达事件处理方法，实现数据接收。
        private void OnCharReceived(object sender, SerialDataReceivedEventArgs e)
		{
            byte[] buf = new byte[FRAME_BUFSIZE];
            int result = port.Read(buf, 0, FRAME_BUFSIZE);        
            //收到的信息,每次最多接收字节数为Frame.FRAME_BUFSIZE
            byte[] b = new byte[result];                   //构造一个byte类数组,其长度为实际收到的长度
            for (int i = 0; i < result; i++)                  
                b[i] = buf[i];
            PhySap.UPQueue.Enqueue(b);                //向上交高一层,物理层SAP的上行队列
        }

        //物理层协议处理方法，向媒体发送数据，数据接收由OnCharReceived()处理。
        public void Run()
        {
            if (!port.IsOpen)
                return;

            int size = port.BytesToRead;

            if (size != 0)
            {
                byte[] buf = new byte[size];
                int result = port.Read(buf, 0, size);
                //收到的信息,每次最多接收字节数为Frame.FRAME_BUFSIZE
                byte[] b = new byte[result];                   //构造一个byte类数组,其长度为实际收到的长度
                for (int i = 0; i < result; i++)
                    b[i] = buf[i];
                PhySap.UPQueue.Enqueue(b);                //向上交高一层,物理层SAP的上行队列
            }

            while (!PhySap.DOWNQueueIsEmpty())     //物理层SAP下行队列非空，通过物理层发送数据
                SendBytes();
        }

        //高层调用物理层的服务，从物理层接收数据。
        public byte[] Receive()
        {
            byte[] buffer = null;
            if (!PhySap.UPQueueIsEmpty())
                buffer = (byte[])PhySap.UPQueue.Dequeue();
            return buffer;
        }
	}
}
