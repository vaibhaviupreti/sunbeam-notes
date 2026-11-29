namespace ConsoleInputMethod
{
    public class Program
    {
        static void Main(string[] args)
        {
            string str = "1234";
            string str3 = "hii";

            #region Parse Method

            int num = int.Parse(str);
            Console.WriteLine($"Num:{num} type:{num.GetType()}");
            #endregion

            #region type conversion using Convert Class

            string str1 = Console.ReadLine();
            int num2 = Convert.ToInt32(str1);
            Console.WriteLine($"num2:{num2} ");
            #endregion

            //-32768 to +32767
            unchecked
            {
                short num1 = 32767;
                num1++;
                Console.WriteLine($"num1:{num1}");
            }
            checked
            {
                short num1 = 32767;
                num1++;
                Console.WriteLine($"num1:{num1}");
            }
        }
    }
}
