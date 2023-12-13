using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using System.Threading;
using System.Runtime.InteropServices;

using NetProject;

namespace DataLink_Exp
{
    public partial class MainForm : Form
    {
        static MainForm mHANDLE=null;        //主窗体名柄，在线程中访问
        static Thread Mon_Thread=null;        //监视线程
        private ChildForm sendForm = null;     //发送子窗口对象
        private ChildForm rcvForm = null;        //接收子窗口对象

        static Physical PHL = null;                //物理层实体
        static DataLink DLL = null;               //数据链路层实体

        delegate void SetTextCallback(byte[] buffer);

        public MainForm()
        {
            InitializeComponent();
             mHANDLE = this;
        }

        private void MainForm_Load(object sender, EventArgs e)
        {
            //初始化，创建子窗体，启动监视线程
            sendForm = new ChildForm();
            sendForm.MdiParent = this;
            sendForm.Text = "发送窗口";
            //this.MdiChildren.Length.ToString();
            sendForm.Name = "SendWindow";
            sendForm.Show();

            rcvForm = new ChildForm();
            rcvForm.MdiParent = this;
            rcvForm.Text = "接收窗口";
            rcvForm.Name = "ReceiveWindow";
            rcvForm.rtxBox.ReadOnly = true;
            rcvForm.Show();

//            CheckForIllegalCrossThreadCalls = false;    //指示是否捕获对错误线程的调用，这些调用访问控件的 Handle 属性。
            //否则线程运行时将发生异常。
            //排列子窗体
            this.LayoutMdi(System.Windows.Forms.MdiLayout.TileVertical);//其他排列方法： Cascade、TileHorizontal

            PHL = new Physical("COM1");        //创建物理层对象，使用COM1口

            DLL = new DataLink();                 //创建数据链路层对象
            DLL.setPHL(PHL);                          //连接物理层

            sendForm.Enabled = false;           //发送窗口禁止编辑

            //创建并启动监视线程
            Mon_Thread = new Thread(new ThreadStart(this.MonitorThread));
            Mon_Thread.Start();
        }

        private void disconnect_Click(object sender, EventArgs e)
        {  //关闭串行口
            PHL.Close();
            connect.Enabled = true;
            sendForm.Enabled = false;
        }

        private void connect_Click(object sender, EventArgs e)
        {   //打开串行口
//            port = new SerialPort("COM1", 9600, Parity.None, 8, StopBits.One);
            PHL.Open();
            sendForm.Enabled = true;
            connect.Enabled = false;
            disconnect.Enabled = true;
        }

        private  void Receive(byte []  buffer)   //接收数据并显示
        {
            //写实际接收代码
            if (this.rcvForm.rtxBox.InvokeRequired)
            {
                SetTextCallback d = new SetTextCallback(Receive);
                this.Invoke(d, new object[] {buffer });
            }
            else
            {
                string Msg = Encoding.Unicode.GetString(buffer, 0, buffer.Length);    //编码格式转换
                this.rcvForm.rtxBox.Text += Msg;                           //收到的信息显示
            }
        }

        public static void Send(string Msg)
        {  //发送子窗体高层向低层发送数据(使用<Ctrl>+<T>)
           byte[] buffer = Encoding.Unicode.GetBytes(Msg);        //发送前进行编码格式转换
           DLL.Send(buffer);
//            PHL.Send(buf);  //数据送物理层SAP下行队列，发送数据（物理层实验用）
        }

        //监视线程函数，运行协议处理方法，接收传输给当前应用的数据。
        private void MonitorThread()    
        {
            byte []Msg;
 
            while (true)
            {
                DLL.Run();                                      //运行数据链路层协议处理方法
                if ((Msg = DLL.Receive()) != null)      //数据链路层有向高层递交的数据？
                {                                                  //是，从数据链路层接收数据（数据存储在Msg中）
                    Receive(Msg);                             //送接收处理(本例为数据直接显示在子窗体中)
                }
            }
        }

        private void arrToolStripMenuItem_Click(object sender, EventArgs e)
        {
            //排列子窗体
            this.LayoutMdi(System.Windows.Forms.MdiLayout.TileVertical);
            //还有其他排列方法： Cascade、TileHorizontal
        }

        private void exitToolStripMenuItem_Click(object sender, EventArgs e)
        {
            Close();
        }

        private void MainForm_FormClosed(object sender, FormClosedEventArgs e)
        {
            if (Mon_Thread != null)
                Mon_Thread.Abort();
        }
    }
}