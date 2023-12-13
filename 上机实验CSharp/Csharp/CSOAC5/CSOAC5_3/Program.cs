using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

struct Student
{
    public long ID;
    public string Name;
    public int Age;
    public string Address;
}

class Program
{
    static void Main(string[] args)
    {
        // 创建学生列表
        Student[] students = {
      new Student { ID = 21200107138, Name = "孙航", Age = 20, Address = "江苏省如皋市" },
      new Student { ID = 21200107139, Name = "张三", Age = 21, Address = "江苏省虎丘区" },
      new Student { ID = 21200107140, Name = "李四", Age = 22, Address = "上海市静安区" }
    };

        // 写入文件
        string filePath = @"D:\students.txt";
        using (StreamWriter sw = File.CreateText(filePath))
        {
            foreach (Student student in students)
            {
                sw.WriteLine($"{student.ID},{student.Name},{student.Age},{student.Address}");
            }
        }
        Console.WriteLine("已经成功写入.");

        // 读取文件内容并输出到控制台
        using (StreamReader sr = File.OpenText(filePath))
        {
            Console.WriteLine("读取出如下数据");
            string fileContent = sr.ReadToEnd();
            Console.WriteLine(fileContent);
            Console.ReadKey();
        }
    }
}
