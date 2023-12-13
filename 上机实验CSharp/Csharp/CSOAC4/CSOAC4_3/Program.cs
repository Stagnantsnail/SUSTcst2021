using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC4_3
{
    abstract class Role
    {
        private string user_name;
        private string pass_word;
        private string per_mission;

        public string Username
        {
            get { return user_name; }
            set { user_name = value; }
        }

        public string Password
        {
            get { return pass_word; }
            set { pass_word = value; }
        }

        public string Permission
        {
            get { return per_mission; }
            set { per_mission = value; }
        }

        public abstract void Play();

        public Role(string username, string password, string permission)
        {
            user_name = username;
            pass_word = password;
            per_mission = permission;
        }

        public Role(string username, string password) : this(username, password, "default")
        {
        }
    }

    class Student : Role
    {
        private string _number;
        private static string _telephone;

        public string Number
        {
            get { return _number; }
            set { _number = value; }
        }

        public static string Telephone
        {
            get { return _telephone; }
            set { _telephone = value; }
        }

        public override void Play()
        {
            Console.WriteLine("用户名： " + Username);
        }


        public Student(string username, string password, string number, string permission) : base(username, password, permission)
        {
            _number = number;
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            // 生成Student对象并测试方法
            Student student1 = new Student("孙航", "12345", "001", "admin");
            student1.Play();

            // 测试静态成员变量的使用
            Student.Telephone = "15190953096";
            Console.WriteLine("孙航的电话号码是" + Student.Telephone);

            Console.ReadLine();
        }
    }
}
