/******************************************
 * 文件名: SAP.cs                          *
 * 最后修改日期:  9/18/2008                 *
 * Copy Right:苏州科技学院 Embedded  LAB.   *
 *****************************************/

using System;
using System.Collections;

namespace NetProject
{
	/// <summary>
        /// 服务访问点类,协议数据的上行队列和下行队列。
	/// </summary>
    public class SAP	
	{	
	   //创建线程安全队列
		public Queue  UPQueue=Queue.Synchronized(new Queue());	        //上行队列
		public Queue  DOWNQueue=Queue.Synchronized(new Queue()) ;	//下行队列
	/// <summary>
        /// 判断上行队列是否为空。
        /// </summary>
        /// <returns></returns>
		public  bool UPQueueIsEmpty()
		{ 
			if( UPQueue.Count>0)
				return false;
			else
				return true;
		}
        /// <summary>
        /// 判断下行队列是否为空。
        /// </summary>
        /// <returns></returns>
		public  bool DOWNQueueIsEmpty()
		{
			if( DOWNQueue.Count>0)
				return false;
			else
				return true;
		}
	}
}