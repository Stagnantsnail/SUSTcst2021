using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC5_1
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Directory.CreateDirectory($"D:\\21200107138");
            string filePath = $"D:\\21200107138\\file1.txt";
            using (StreamWriter sw = File.CreateText(filePath))
            {
                sw.WriteLine("21200107138孙航");
            }
            // 复制文件
            string copyFilePath = $"D:\\21200107138\\file1.txt";
            // 移动文件
            string moveFilePath = $"D:\\file2.txt";
            File.Move(copyFilePath, moveFilePath);
            Console.WriteLine($"文件 {copyFilePath} 已经成功移动到 {moveFilePath}.");
            Console.ReadKey();
        }
    }
}
