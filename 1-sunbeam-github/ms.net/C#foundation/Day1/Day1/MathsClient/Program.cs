using MathsLibrary;

namespace MathsClient
{
    internal class Program
    {
        static void Main(string[] args)
        {

            Maths maths = new Maths();
            int num1 = 10, num2 = 20;
            int result = maths.Add(num1, num2);
            Console.WriteLine($"Result: {result}");
            //Console.WriteLine("Hello, World!");
        }
    }
}
