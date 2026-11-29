using System;
using System.Reflection;

namespace ReflectionApp
{
    internal class Program
    {
        static void Main(string[] args)
        {
            // Load Assembly
            Assembly asm = Assembly.LoadFrom("MathsLib.dll");

            // Load type
            Type t = asm.GetType("MathsLib.Maths");
            Console.WriteLine("hello11, " + t.FullName);

            // Create object
            object obj = Activator.CreateInstance(t);

            while (true)
            {
                Console.WriteLine("\n------ Menu ------");
                Console.WriteLine("1. Sum");
                Console.WriteLine("2. Subtract");
                Console.WriteLine("3. Multiply");
                Console.WriteLine("4. Divide");
                Console.WriteLine("5. Exit");
                Console.Write("Enter choice: ");

                int choice = int.Parse(Console.ReadLine());

                if (choice == 5)
                {
                    Console.WriteLine("Exiting...");
                    break;
                }

                // Ask numbers BEFORE calling method
                Console.Write("Enter first number: ");
                int a = int.Parse(Console.ReadLine());

                Console.Write("Enter second number: ");
                int b = int.Parse(Console.ReadLine());

                MethodInfo method = null;

                switch (choice)
                {
                    case 1:
                        method = t.GetMethod("Sum");
                        break;

                    case 2:
                        method = t.GetMethod("Subtract");
                        break;

                    case 3:
                        method = t.GetMethod("Multiply");
                        break;

                    case 4:
                        method = t.GetMethod("Divide");
                        break;
                    //case 5:
                    //    Console.WriteLine("Exiting...");
                    //    break;

                    default:
                        Console.WriteLine("Invalid Choice");
                        continue;
                }

                // Call the method using reflection
                object result = method.Invoke(obj, new object[] { a, b });

                Console.WriteLine("Result = " + result);
            }
        }
    }
}
