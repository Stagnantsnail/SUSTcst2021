using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.InteropServices;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC2_2
{
    internal class Program
    {
        static void Main(string[] args)
        {
            double pi = 0;
            double fpi = 0;
            double x = 0;
            double y = 0;
            for (double n = 1;n <= 200; n++) x += 1 / (4 * n - 3);
            for (double n = 1;n <= 200; n++) y -= 1 / (4 * n - 1);
            fpi = x + y;
            pi = 4* fpi;
            Console.WriteLine("π的值为" +pi);
            Console.ReadLine();
        }
    }
}
