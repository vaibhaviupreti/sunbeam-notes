namespace EnumDemo
{


    //enum:int  //enum:short   enum:double
    enum Weekdays
    {
        Sun,
        Mon,
        tues,
        Wed,
        Thu,
        Fri,
        Sat
            
    }

    enum Menus
    {
        Add,Sub,Mul,Div
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            Weekdays w=new Weekdays();
            Console.WriteLine($"w:{w}   ordinal:{(int)w}");
            Weekdays w1=Weekdays.Sat;
            Console.WriteLine($"w1:{w1}   ordinal:{(int)w1}");

            Weekdays w2=(Weekdays)5;
            Console.WriteLine($"w2:{w2}   ordinal:{(int)w2}");
            Console.WriteLine();

            Array menus=Enum.GetValues(typeof(Menus));
            foreach (var i in menus)
            {
                Console.WriteLine($"{(int)i}.{i}");
                
            }
            Console.WriteLine("enter the choice");
            int ch = Convert.ToInt32(Console.ReadLine());
            Menus m = (Menus)ch;
            Console.WriteLine($"your choice is{m}");
        }
    }
}
