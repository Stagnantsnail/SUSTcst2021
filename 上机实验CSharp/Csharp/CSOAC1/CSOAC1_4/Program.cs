using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC1_4
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("请输入一个整数值X");
            String a = Console.ReadLine();
            double x = double.Parse(a);
            if (x >= 1)
            {
                Console.WriteLine("y的值为{0}",2*x+1);
            }
            else
            {
                Console.WriteLine("y的值为{0}", (3 * x) / (x - 1));
            }
            Console.ReadKey();
        }
    }
}
