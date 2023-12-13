using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC4_2
{
    internal class Program
    {
        static void compute(int a, int b, ref int sum, ref int sub, out int mul, out double quo)
        {
            sum = a + b;
            sub = a - b;
            mul = a * b;
            quo = b != 0 ? (double)a / b : 0;
        }

        static void Main(string[] args)
        {
            int a = 107, b = 138;
            int sumRef = 0, subRef = 0, mulRef = 0;
            double quoOut = 0;

            compute(a, b, ref sumRef, ref subRef, out mulRef, out quoOut);

            Console.WriteLine("a+b的结果为：" + sumRef);
            Console.WriteLine("a-b的结果为：" + subRef);
            Console.WriteLine("a*b的结果为：" + mulRef);
            Console.WriteLine("a/b的结果为：" + quoOut);

            Console.ReadLine();
        }
        
    }
}
