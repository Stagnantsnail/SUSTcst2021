using System;
using System.Collections.Generic;
using System.Text;
using System.Net;
using System.Net.Sockets;

namespace ChatServer
{
    class Program
    {
        static void Main(string[] args)
        {
            Socket client;
            IPAddress hostIPAddress = IPAddress.Parse("127.0.0.1");
            string serverPort = "6666";
            //本地主机终结点
            IPEndPoint ServerIPEndPoint = new IPEndPoint(hostIPAddress, Int32.Parse(serverPort));

            // 创建Socket
            Socket serverSocket = new Socket(AddressFamily.InterNetwork, SocketType.Stream, ProtocolType.Tcp);
            //使 Socket 与一个本地终结点相关联
            serverSocket.Bind(ServerIPEndPoint);
            //进入监听状态
            serverSocket.Listen(5);

            byte[] buffer = new byte[1024];
            string msg = "Server:";
            while (true)
            {
                //等待客户端的连接
                client = serverSocket.Accept();
                while (true)
                {
                    //接收数据
                    int ret = client.Receive(buffer);
                    string recvMsg = Encoding.ASCII.GetString(buffer, 0, ret);
                    string msg1 = msg + recvMsg;    //编码格式转换
                    System.Console.WriteLine(msg1);
                    buffer = Encoding.ASCII.GetBytes(msg1);
                    //发送数据
                    client.Send(buffer);
                    if (recvMsg == "end.")
                        break;
                }
                client.Close();
            }
        }
    }
}