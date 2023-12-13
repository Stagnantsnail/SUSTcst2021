using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace CSOAC6_2
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }
        string path = @"E:\main";
        string checktxt = "";
        public static void ForeachFile(string filePathByForeach, ref List<string> result)

        {
            DirectoryInfo theFolder = new DirectoryInfo(filePathByForeach);
            DirectoryInfo[] dirInfo = theFolder.GetDirectories();//获取所在目录的文件夹
            FileInfo[] file = theFolder.GetFiles();//获取所在目录的文件

            foreach (FileInfo fileItem in file) //遍历文件
            {
                result.Add(fileItem.DirectoryName + "\\" + fileItem.Name);
            }
            //遍历文件夹
            foreach (DirectoryInfo NextFolder in dirInfo)
            {
                ForeachFile(NextFolder.FullName, ref result);
            }
        }
        private void listBox1_SelectedIndexChanged(object sender, EventArgs e)
        {

        }

        private void listBox2_SelectedIndexChanged(object sender, EventArgs e)
        {

        }

        private void button1_Click_1(object sender, EventArgs e)
        {
            List<string> files = new List<string>();
            ForeachFile(path, ref files);
            foreach (var f in files)
            {
                try
                {
                    string txt = "";
                    using (StreamReader sr = new StreamReader(f.ToString()))
                    {
                        string line;
                        while ((line = sr.ReadLine()) != null)
                        {
                            txt += line + "\n";
                            Console.WriteLine(line);
                        }
                    }
                    if (checktxt == "")
                    {
                        listBox1.Items.Add(f.ToString());
                        checktxt = txt;
                    }
                    else if (txt == checktxt)
                    {
                        listBox1.Items.Add(f.ToString());
                    }
                    else
                    {
                        listBox2.Items.Add(f.ToString());
                    }


                }
                catch
                {
                    Console.WriteLine("此文件不可读:");
                }
            }
        }
    }
}
