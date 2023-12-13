/*****************************************
 *	文件名：	Entry.cs                                        *
 * 文件描述:   网络实体接口定义。        *
 *	最后修改日期：	9/18/2008	                        *
 *  Copy Right:苏州科技学院 Embedded  LAB.    *
 ****************************************/
namespace NetProject
{
    /// <summary>
    /// Entry 的摘要说明。
    /// 网络实体接口提供PDU处理的通用方法，以便由它的实现向高层提供
    /// 服务，通过Run()方法处理协议，Send()和Receive()方法为它的高层提供
    /// 数据收发服务。
    /// </summary>
    interface Entry
    {
        void Send(byte [] buffer);
        byte[] Receive();
        void Run();
    }
}
