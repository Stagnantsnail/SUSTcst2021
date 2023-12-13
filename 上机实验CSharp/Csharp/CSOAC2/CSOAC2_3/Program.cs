using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC2_3
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Console.Write("请输入行数：");
            int x = int.Parse(Console.ReadLine());
            Console.Write("请输入列数：");
            int y = int.Parse(Console.ReadLine());
            for (int i = 1; i <= x; i++)
            {
                for (int j = 0; j < i; j++)
                {
                    Console.Write(" ");
                }
                for (int k = 1; k <= y; k++)
                {
                    Console.Write("*");
                }
                Console.WriteLine();
            }
            for(int i = 1; i <= x;i++)
            {
                for (int j = y-i+1;j > 0; j--)
                { 
                    Console.Write(" ");
                }
                for (int k = 1; k <= y; k++)
                {
                    Console.Write("*");
                }
                Console.WriteLine();
            }
            Console.ReadKey();
        }
    }
}
