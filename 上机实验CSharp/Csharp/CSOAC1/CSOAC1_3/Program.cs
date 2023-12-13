using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC1_3
{
    internal class Program
    {
        static void Main(string[] args)
        {

            Console.WriteLine("请输入两个整数分别赋值给a和b");
            String x = Console.ReadLine();
            String y = Console.ReadLine();
            int a = int.Parse(x);
            int b = int.Parse(y);
            if (a < b)
            {
                Console.WriteLine("a = {0}", a);
                Console.WriteLine("b = {0}", b);
            }
            else if(a == b )
            {
                Console.WriteLine("a与b相同，都为{0}",a);
            }
            else if (a > b)
            {
                Console.WriteLine("b = {0}", b);
                Console.WriteLine("a = {0}", a);
            }
            Console.ReadKey();
        }
    }
}
