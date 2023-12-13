using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC2
{
    internal class CSOAC2_1
    {
        static void Main(string[] args)
        {
            int s = 0;
            int s1 = 0;
            int s2 = 0;
            int i;
            for (i = 1; i <= 100; i += 2) s1 += i;
            for (i = 2; i <= 100; i += 2) s2 -= i;
            s = s1 + s2;
            Console.WriteLine(s);
            Console.ReadKey();

        }
    }
}
