/*****************************************
 *	文件名：	Frame.cs                                 	    *
 *	最后修改日期：	9/18/2008	                        *
 *  Copy Right:苏州科技学院 Embedded  LAB.    *
 ****************************************/

namespace NetProject
{
	class Frame	//传输帧类
	{
        public const int FRAME_BUFSIZE = 255;		                    //最大帧长
        public const int DATA_BUFSIZE = FRAME_BUFSIZE - 10; 	//数据部分长度，网络层上传送数据的总长度
		public enum  frame_kind			// 帧类型定义
			                {DATA = 0, ACK = 1, REQ = 2, NAK = 3 };
       
        /// <summary>
        /// 定义帧格式
        ///  ----------------------------------------------------------------------------------------------------------
        ///｜cFlag｜iFlength ｜ kind ｜ seq ｜ ack	｜      info	     ｜ cFcs ｜cEndFlag|
        ///  ----------------------------------------------------------------------------------------------------------
        ///      1B          1B          1B        1B           1B         DATA_BUFSIZE       4B        1B
        ///
        /// </summary>	
		public struct FRAME{
			public byte cFlag;			    //帧的起始标志（0x7e）
			public byte  iFlength;			//帧长(数据部分)
			public frame_kind kind;		//帧类型
			public byte seq;			        //发送帧编号
			public byte ack;			        //确认帧编号
			public byte[] info;			    //数据部分,长度为DATA_BUFSIZE
			public int cFcs;			        //帧校验部分
			public byte cEndFlag;			//帧的结束标志（0x7e）
		}
	}
}