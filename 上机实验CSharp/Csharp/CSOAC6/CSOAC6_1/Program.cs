using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading.Tasks;

namespace CSOAC6_1
{
    internal class Program
    {
        static void Main(string[] args)
        {
            string path = @"E:\main\abc.txt";
            string text = File.ReadAllText(path);
            string[] words = text.Split(new char[] { ' ', '\r', '\n' }, StringSplitOptions.RemoveEmptyEntries);
            int count = words.Length;
            Console.WriteLine("单词个数为：" + count);
            Console.ReadKey();
        }
    }
}
