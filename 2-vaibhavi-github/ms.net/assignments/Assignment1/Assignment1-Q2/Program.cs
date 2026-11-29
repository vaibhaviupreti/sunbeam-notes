namespace Assignment1_02
{
    internal class Program
    {
        static int printMessage()
        {
            Console.WriteLine("Select an option:");
            Console.WriteLine("Select 0 to exit.");
            Console.WriteLine("Select 1 for addition.");
            Console.WriteLine("Select 2 for subtraction.");
            Console.WriteLine("Select 3 for multiplication.");
            Console.WriteLine("Select 4 for division.");
            return Convert.ToInt32(Console.ReadLine());
        }

        static void Main(string[] args)
        {
            int num1, num2;
            Console.Write("Enter 2 numbers: ");
            num1 = Convert.ToInt32(Console.ReadLine());
            num2 = Convert.ToInt32(Console.ReadLine());

            int choice = printMessage();

            switch (choice)
            {
                case 0:
                    Console.WriteLine("Exiting...");
                    break;

                case 1:
                    Console.WriteLine($"Addition of {num1} and {num2} is: {num1 + num2}");
                    break;

                case 2:
                    Console.WriteLine($"Subtraction of {num1} and {num2} is: {num1 - num2}");
                    break;

                case 3:
                    Console.WriteLine($"Multiplication of {num1} and {num2} is: {num1 * num2}");
                    break;

                case 4:
                    if (num2 == 0)
                        Console.WriteLine("Division by zero is not allowed.");
                    else
                    {
                        double result = (double)num1 / num2;
                        Console.WriteLine($"Division of {num1} by {num2} is: {result}");
                    }
                    break;

                default:
                    Console.WriteLine("Invalid option");
                    break;
            }

            Console.WriteLine("Press any key to exit...");
            Console.ReadKey();
        }
    }
}
