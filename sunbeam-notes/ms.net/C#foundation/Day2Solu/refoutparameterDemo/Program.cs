


namespace refoutparameterDemo
{

     class MyInt
    {
        public int num;

        public MyInt(int num)
        {
            this.num = num;
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {

            int n1 = 10;
            int n2 = 20;
            Console.WriteLine("before swap1  n1={0} n2={1}", n1, n2);
            Swap1(n1, n2);
            Console.WriteLine("After swap1  n1={0} n2={1}", n1, n2);
            Console.WriteLine("Hello, World!");

            MyInt n3 = new MyInt(40);
            MyInt n4 = new MyInt(50);
            Console.WriteLine();
            Console.WriteLine("before swap1  n3={0} n4={1}", n3.num, n4.num);
            //Swap2(n3.num,n4.num);
            Swap3(n3, n4);

            Console.WriteLine("After swap1  n3={0} n4={1}", n3.num, n4.num);
            //Swap3(n3, n4);
            Console.WriteLine();
            Console.WriteLine("before swap1  n1={0} n2={1}", n1, n2);
            Swap5( ref n1,ref n2);
            Console.WriteLine("After swap1  n1={0} n2={1}", n1, n2);

            double result;
            int a = 22;
            int b = 11;

            if(Divide(a, b, out result))
            {
                Console.WriteLine("Success Result:{0}",result);
            }
            else
                Console.WriteLine("no Result:{0}", result);





        }

        private static void Swap5(ref int n1, ref int n2)
        {
            int temp = n1;
            n1 = n2;
            n2 = temp;
            Console.WriteLine("inside swap1  n1={0} n2={1}", n1, n2);

        }
       static bool Divide(int num1,int num2,out double result)
        {
            if(num2==0)
            {
                result = 0;
                return false;
            }
            else
            {
                result = num1 / num2;
                return true;
            }

        }

        private static void Swap2(int n3,int n4)
        {
            int temp = n3;
            n3 = n4;
            n4 = temp;
            Console.WriteLine("inside swap1  n3={0} n4={1}", n3, n4);
        }

        private static void Swap3(MyInt n3, MyInt n4)
        {
            int temp = n3.num;
            n3.num = n4.num;
            n4.num= temp;
            Console.WriteLine("inside swap1  n3={0} n4={1}", n3, n4);
        }

        private static void Swap1(int n1, int n2)
        {
            int temp = n1;
            n1 = n2;
            n2 = temp;
            Console.WriteLine("inside swap1  n1={0} n2={1}",n1,n2);
        }
    }
}
