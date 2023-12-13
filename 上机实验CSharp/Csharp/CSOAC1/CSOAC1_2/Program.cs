using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC1_2
{
    public class Program
    {
        static void Main(string[] args)
        { 
            int a = 5;
            int b = 5;
            double x = 3.89;
            double y = 3.89;
            long p = 25432;
            long q = 19958;
            float u = 8.345f;
            float n = 6.58f;
            Console.WriteLine("a与b的和为{0}" ,a + b);
            Console.WriteLine("a与b的差为{0}", a - b);
            Console.WriteLine("a与b的积为{0}", a * b);
            Console.WriteLine("a与b的商为{0}", a / b);
            Console.WriteLine("x与y的和为{0}", x + y);
            Console.WriteLine("x与y的差为{0}", x - y);
            Console.WriteLine("x与y的积为{0}", x * y);
            Console.WriteLine("x与y的商为{0}", x / y);
            Console.WriteLine("p与q的和为{0}", p + q);
            Console.WriteLine("p与q的差为{0}", p - q);
            Console.WriteLine("p与q的积为{0}", p * q);
            Console.WriteLine("p与q的商为{0}", p / q);
            Console.WriteLine("u与n的和为{0}", u + n);
            Console.WriteLine("u与n的差为{0}", u - n);
            Console.WriteLine("u与n的积为{0}", u * n);
            Console.WriteLine("u与n的商为{0}", u / n);
            Console.ReadKey();
        }
    }
}
