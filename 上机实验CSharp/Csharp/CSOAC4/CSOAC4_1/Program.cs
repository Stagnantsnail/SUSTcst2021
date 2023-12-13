using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC4_1
{
    class Vehicle
    {
        private int speed; // 速度
        private int size; // 体积

        public int Speed // 属性：速度
        {
            get { return speed; }
            set { speed = value; }
        }

        public int Size // 属性：体积
        {
            get { return size; }
            set { size = value; }
        }

        public void Move() // 方法：移动
        {
            Console.WriteLine("交通工具开始移动！");
        }

        public void SpeedUp() // 方法：加速
        {
            speed += 10;
        }

        public void SpeedDown() // 方法：减速
        {
            speed -= 10;
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            Vehicle vehicle = new Vehicle(); // 创建实例

            vehicle.Speed = 50;
            vehicle.Size = 10;

            Console.WriteLine("交通工具的速度为：" + vehicle.Speed + " km/h");
            Console.WriteLine("交通工具的体积为：" + vehicle.Size + " 立方米");

            vehicle.SpeedUp(); // 调用加速方法

            Console.WriteLine("加速后交通工具的速度为：" + vehicle.Speed + " km/h");

            vehicle.SpeedDown(); // 调用减速方法
            vehicle.SpeedDown(); // 调用减速方法

            Console.WriteLine("两次减速后交通工具的速度为：" + vehicle.Speed + " km/h");
            Console.ReadLine();
        }
    }
}
