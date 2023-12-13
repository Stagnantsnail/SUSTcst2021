using System;
using System.Collections.Generic;
using System.Text;
using System.Net; 
using System.Net.Sockets;
using System.IO;

namespace ChatClient
{
    class Program
    {
        static void Main(string[] args)
        {
            byte[] recvMsg = new byte[1024];
            IPAddress hostIPAddress=IPAddress.Parse("127.0.0.1");
            string clientPort = "7666";
            string serverPort = "6666";
            IPEndPoint ClientIPEndPoint = new IPEndPoint(hostIPAddress, Int32.Parse(clientPort));
            //本地主机终结点
            IPEndPoint ServerIPEndPoint = new IPEndPoint(hostIPAddress, Int32.Parse(serverPort));
            //远程服务器终结点
            // 创建socket
            Socket clientSocket = new Socket(AddressFamily.InterNetwork, SocketType.Stream, ProtocolType.Tcp);
            //使 Socket 与一个本地终结点相关联
            clientSocket.Bind(ClientIPEndPoint);
            try
            {
                clientSocket.Connect(ServerIPEndPoint); //尝试连接远程主机
                while(true)
                {
                    System.Console.WriteLine("请输入:");
                    string msg = System.Console.ReadLine();
                    byte[] msgBuff = Encoding.Unicode.GetBytes(msg);
                    clientSocket.Send(msgBuff);         //发送数据

                    if (msg == "end.")
                        break;

                    int ret = clientSocket.Receive(recvMsg);     //接收数据
                    System.Console.WriteLine(Encoding.Unicode.GetString(recvMsg, 0,ret));    //编码格式转换
                }
                clientSocket.Close();

            }             
            catch (ArgumentNullException ae)//处理参数为空引用异常
            {
                Console.WriteLine("ArgumentNullException : {0}", ae.ToString());
            }             
            catch (SocketException se)//处理操作系统异常
            {
                Console.WriteLine("SocketException : {0}", se.ToString());
            }
            catch (Exception e)
            {
                Console.WriteLine("Unexpected exception : {0}", e.ToString());
            }

        }
    }
}
