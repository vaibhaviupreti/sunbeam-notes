using System;
using MathLib;

namespace ConsoleApp1
{
    public class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("Enter value of X");
            string xvalue = Console.ReadLine();

            Console.WriteLine("Enter value of Y");
            string yvalue = Console.ReadLine();


            int i = Convert.ToInt32(xvalue);
            int j = Convert.ToInt32(yvalue);

            Maths obj = new Maths();

            int result = obj.Add(i, j);

            Console.WriteLine(result);
            Console.ReadLine();
        }

     
    }

}
