using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC5_2
{
    internal class Program
    {
        static void Main(string[] args)
        {// 创建文件并写入内容
            string filePath = @"D:\test.txt";
            using (StreamWriter sw = File.CreateText(filePath))
            {
                sw.WriteLine("21200107138孙航");
            }
            Console.WriteLine("已经成功写入.");

            // 读取文件内容并输出到控制台
            using (StreamReader sr = File.OpenText(filePath))
            {
                string fileContent = sr.ReadToEnd();
                Console.WriteLine("文件读取结果");
                Console.WriteLine(fileContent);
                Console.ReadKey();
            }
        }
    }
}
