namespace _06Demo_Delegates
{
    delegate bool MyDelegate(int i);

    internal class Program
    {
        static void Main(string[] args)
        {
            
            MyDelegate pointer = new MyDelegate(Check);
            //bool result = Check(30);
            bool result = pointer(30);

            Console.WriteLine(result);
            Console.ReadLine();
        }

        public static bool Check(int i)
        {
            return (i > 20);
        }
    }
}
