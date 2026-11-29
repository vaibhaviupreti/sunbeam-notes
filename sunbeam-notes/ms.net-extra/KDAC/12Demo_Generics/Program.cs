namespace _12Demo_Generics
{
    internal class Program
    {
        static void Main(string[] args)
        {
            #region Use Own Generic Type
            ////int x = 100;
            ////int y = 200;
            ////Console.WriteLine("Before SWAP x = " + 
            ////                    x.ToString() + " y = " + y.ToString()); ;

            ////Maths obj = new Maths(); 
            ////obj.Swap(ref x, ref y);

            ////Console.WriteLine("After SWAP x = " +
            ////                   x.ToString() + " y = " + y.ToString()); ;


            int x = 100;
            int y = 200;
            Console.WriteLine("Before SWAP x = " +
                                x.ToString() + " y = " + y.ToString()); ;

            Maths<int> obj = new Maths<int>();
            obj.Swap(ref x, ref y);

            Console.WriteLine("After SWAP x = " +
                               x.ToString() + " y = " + y.ToString()); ;


            string s1 = "Hello";
            string s2 = "World";
            Console.WriteLine("Before SWAP s1 = " +
                                s1 + " s2 = " + s2);

            Maths<string> obj1 = new Maths<string>();
            obj1.Swap(ref s1, ref s2);

            Console.WriteLine("After SWAP s1 = " +
                                  s1 + " s2 = " + s2);


            #endregion

            #region TryOuts
            //Maths obj = new Maths();
            //int result = obj.Add(10, 20);
            //Console.WriteLine(result);

            //obj.Swap<string>()

            //SpecialMaths<string, int, bool, short> obj =
            //new SpecialMaths<string, int, bool, short>();

            //obj.SomeNonsenseMethod()
            #endregion


            Console.ReadLine();

        }
    }

    #region Generic Maths Class
    //public class Maths
    //{
    //    public int Add(int x, int y)
    //    {
    //        return x + y;
    //    }
    //    public void Swap<T>(ref T x, ref T y)
    //    {
    //        T z = x;
    //        x = y;
    //        y = z;
    //    }
    //}


    public class Maths<T>
    {
        public void Swap(ref T x, ref T y)
        {
            T z = x;
            x = y;
            y = z;
        }
    }

    //public class SpecialMaths: Maths<string>
    public class SpecialMaths<P,Q,R,S> : Maths<P>
    {
        public S SomeNonsenseMethod(P p1, Q p2, R p3, S p4)
        {
            return p4;
        }
    }

    #endregion
}
