namespace MethodDemo
{

    internal class Program  //default access specifier
    {

           static void Add(int x,int y)
        {
            int result = x + y;
            Console.WriteLine("Result:"+result);
        }


        static void Add(int x, int y,int z)
        {
            int result = x + y+z;
            Console.WriteLine("Result:" + result);
        }

            static void Message(string msg="Hello",string name="Guest")
        {
            Console.WriteLine($"{msg}: {name}");
        }


        static void Main(string[] args)
        {
            Console.WriteLine("Hello, World!");
            Add(10, 20);
            Add(10, 20, 30);
            Message("hello", "Sunbeam");
            Message();
            //static string greet = "Hello";
            string greet = "Hello";
            #region

            void PrintInfo(string name,int age,string addr="anywhere",string email="unkonwn")
            {
                Console.WriteLine($"{greet} Name:{name}  Age:{age} Addr:{addr}  Email:{email}");

            }
            //positional argument//seq
            PrintInfo(name: "sunbeam", age: 27);
            PrintInfo( age: 27, name: "sunbeam");

            PrintInfo("Sunbeam", 25);


            #endregion
        }
    }
}
