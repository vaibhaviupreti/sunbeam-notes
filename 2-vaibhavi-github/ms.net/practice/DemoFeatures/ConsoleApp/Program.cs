using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace ConsoleApp
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("Partial classes testing");
            Maths maths = new Maths();
            Console.WriteLine("enter no1");
            int num1 = int.Parse(Console.ReadLine());
            Console.WriteLine("enter no2");
            int num2 = int.Parse(Console.ReadLine()); 
            int sum = maths.Add(num1,num2);
            Console.WriteLine(sum);
        }
    }
}
