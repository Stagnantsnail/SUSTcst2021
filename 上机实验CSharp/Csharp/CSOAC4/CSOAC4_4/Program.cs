using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace CSOAC4_4
{
    class CzPoint
    {
        private double x;
        private double y;

        public CzPoint(double x, double y)
        {
            this.x = x;
            this.y = y;
        }

        public static bool operator ==(CzPoint point1, CzPoint point2)
        {
            return (point1.x == point2.x && point1.y == point2.y);
        }

        public static bool operator !=(CzPoint point1, CzPoint point2)
        {
            return !(point1 == point2);
        }

        public override bool Equals(object obj)
        {
            if (obj == null || GetType() != obj.GetType())
            {
                return false;
            }

            CzPoint point = (CzPoint)obj;
            return (this.x == point.x && this.y == point.y);
        }

        public override int GetHashCode()
        {
            return x.GetHashCode() ^ y.GetHashCode();
        }
    }

    internal class Program
    {
        static void Main(string[] args)
        {
            CzPoint point1 = new CzPoint(3, 4);
            CzPoint point2 = new CzPoint(3, 4);
            CzPoint point3 = new CzPoint(6, 5);
            CzPoint point4 = new CzPoint(5, 6);

            if (point1 == point2)
            {
                Console.WriteLine("点1与点2的位置相同");
            }
            else
            {
                Console.WriteLine("点1与点2的位置不相同");
            }

            if (point3 == point4)
            {
                Console.WriteLine("点3与点4的位置相同");
            }
            else
            {
                Console.WriteLine("点3与点4的位置不相同");
            }
            Console.ReadKey();
        }
    }
}

