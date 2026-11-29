namespace refOutDemo
{



    
        internal class Program
        {

            //pass by object reference
            class MyInt
            {
                public int num;
                public MyInt(int num)
                {
                    this.num = num;
                }
            }

            //pass by value
            /*static void Swap1(in int x, in int y)
            {
                int temp = x;
                x = y;
                y = temp;
                Console.WriteLine($"in swap1 x:{x} y:{y}");
            }*/
            static void Swap1(int x, int y)
            {
                int temp = x;
                x = y;
                y = temp;
                Console.WriteLine($"in swap1 x:{x} y:{y}");
            }
            static void Main1(string[] args)
            {
                int n1 = 10, n2 = 20;

                #region pass by value
                Console.WriteLine("pass by Value: before swap=> n1:{0} n2:{1}", n1, n2);
                Swap1(n1, n2);
                Console.WriteLine("pass by Value: after swap=> n1:{0} n2:{1}", n1, n2);
                #endregion

                #region pass by object reference
                MyInt n3 = new MyInt(10);
                MyInt n4 = new MyInt(20);
                Console.WriteLine("pass by Value: before swap=> n3:{0} n4:{1}", n3.num, n4.num);

                Swap2(n3, n4);
                Console.WriteLine("pass by Value: after swap=> n3:{0} n4:{1}", n3.num, n4.num);
                #endregion

                #region ref keyword
                int n5 = 70;
                int n6 = 78;
                Console.WriteLine("pass by reference: before swap=> n5:{0} n6:{1}", n5, n6);

                Swap3(ref n5, ref n6);
                Console.WriteLine("pass by reference: after swap=> n5:{0} n6:{1}", n5, n6);
                #endregion



            }

            static void Main()
            {
                #region out paramter
                int num1 = 22;
                int num2 = 7;
                int result = 0;
                Divide(num1, num2, out result);

                if (Divide(num1, num2, out result))
                {
                    Console.WriteLine("sucess Result " + result);

                }
                else
                    Console.WriteLine("No sucess result " + result);
                #endregion
            }

            private static bool Divide(int num1, int num2, out int result)
            {
                if (num2 == 0)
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


            //pass by reference
            private static void Swap3(ref int x, ref int y)
            {
                int temp = x;
                x = y;
                y = temp;
                Console.WriteLine($"in swap2 x:{x} y:{y}");
            }

            //pass by object reference
            private static void Swap2(MyInt x, MyInt y)
            {
                int temp = x.num;
                x.num = y.num;
                y.num = temp;
                Console.WriteLine($"in swap2 x:{x.num} y:{y.num}");
            }
        }
    }


    

