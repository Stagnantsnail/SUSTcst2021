using System;
using System.Collections.Generic;
using System.Linq;
using System.Security;
using System.Security.Cryptography;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC2_4
{
    internal class Program
    {
        static void Main(string[] args)
        {
            int[] number = { 138, 156, 122, 238, 266 };
            String[] name = {"sun", "hang", "li", "lei","man"};
            Array.Sort(number, name);
            for (int i = 0; i < 5; i++)
            {
                Console.WriteLine("学号：{0},姓名：{1}", number[i], name[i]);
            }
            Console.ReadKey();
        }
    }
}
