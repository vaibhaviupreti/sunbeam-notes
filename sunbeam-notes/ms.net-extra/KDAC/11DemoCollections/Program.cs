using System.Collections;
using static _11DemoCollections.Program;

namespace _11DemoCollections
{
    internal class Program
    {
        static void Main(string[] args)
        {
            #region Int Array
            //int[]arr = new int[] { 1, 2, 3 };
            //for (int i = 0; i < arr.Length; i++)
            //{
            //    Console.WriteLine(arr[i]);
            //}
            #endregion

            #region String Array
            //string[] arr = new string[] { "abc", "pqr", "xyz" };
            //for (int i = 0; i < arr.Length; i++)
            //{
            //    Console.WriteLine(arr[i]);
            //}
            #endregion

            #region Emps
            Emp e1 = new Emp();
            e1.No = 11;
            e1.Name = "Jayesh";
            e1.Address = "Pune";


            Emp e2 = new Emp();
            e2.No = 21;
            e2.Name = "Ketan";
            e2.Address = "Pune";


            Emp e3 = new Emp();
            e3.No = 31;
            e3.Name = "Chetan";
            e3.Address = "Pune";
            #endregion

            #region Emp Array
            //Emp[] arr = new Emp[] {e1,e2,e3};

            //Emp[] arr = new Emp[3];
            //arr[0] = e1;
            //arr[1] = e2;
            //arr[2] = e3;

            //for (int i = 0; i < arr.Length; i++)
            //{
            //    Emp emp = arr[i];
            //    Console.WriteLine("Welcome " + emp.Name + " from " + emp.Address);
            //}
            #endregion

            #region Object Array
            //object[] arr = new object[] { 100, "mahesh", e1, true };

            //for (int i = 0; i < arr.Length; i++)
            //{
            //    object obj = arr[i];

            //    if (obj is int)
            //    {
            //        int x = Convert.ToInt32(obj);
            //        Console.WriteLine(x);
            //    }
            //    else if (obj is string)
            //    {
            //        string str = obj.ToString();
            //        Console.WriteLine(str);
            //    }
            //    else if (obj is Emp) 
            //    {
            //        Emp emp = (Emp)obj;
            //        Console.WriteLine(emp.Name + " - " + emp.Address);
            //    }
            //    else
            //    {
            //        Console.WriteLine("Unknown type of data!");
            //    }

            //}
            #endregion

            #region ArrayList

            //ArrayList arr = new ArrayList();
            //arr.Add(100);
            //arr.Add("abcd");
            //arr.Add("xyz");
            //arr.Add(e1);
            //arr.Add(e2);
            //arr.Add(e3);
            //arr.Add(true);

            //for (int i = 0; i < arr.Count; i++)
            //{
            //    object obj = arr[i];

            //    if (obj is int)
            //    {
            //        int x = Convert.ToInt32(obj);
            //        Console.WriteLine(x);
            //    }
            //    else if (obj is string)
            //    {
            //        string str = obj.ToString();
            //        Console.WriteLine(str);
            //    }
            //    else if (obj is Emp)
            //    {
            //        Emp emp = (Emp)obj;
            //        Console.WriteLine(emp.Name + " - " + emp.Address);
            //    }
            //    else
            //    {
            //        Console.WriteLine("Unknown type of data!");
            //    }

            //}
            #endregion

            #region HashTable - Need and Demo
            ////ArrayList arr = new ArrayList();
            ////arr.Add(e1);    
            ////arr.Add(e2);
            ////arr.Add(e3);

            ////for (int i = 0; i < arr.Count; i++)
            ////{
            ////    object obj = arr[i];
            ////    if (obj is Emp)
            ////    {
            ////        Emp emp = (Emp)obj;
            ////        if (emp.No == 21)
            ////        {
            ////            Console.WriteLine(emp.Name);
            ////            break;
            ////        }
            ////    }
            ////}


            //Hashtable arr = new Hashtable();
            //arr.Add(e1.No, e1);
            //arr.Add(e2.No, e2);
            //arr.Add(e3.No, e3);

            //int key = 21;
            //object obj = arr[key];
            //if (obj is Emp)
            //{
            //    Emp emp = (Emp)obj;
            //    Console.WriteLine(emp.Name);
            //}
            #endregion

            #region Use Own Generic Type
            ////int x = 100;
            ////int y = 200;
            ////Console.WriteLine("Before SWAP x = " + 
            ////                    x.ToString() + " y = " + y.ToString()); ;

            ////Maths obj = new Maths(); 
            ////obj.Swap(ref x, ref y);

            ////Console.WriteLine("After SWAP x = " +
            ////                   x.ToString() + " y = " + y.ToString()); ;


            //int x = 100;
            //int y = 200;
            //Console.WriteLine("Before SWAP x = " +
            //                    x.ToString() + " y = " + y.ToString()); ;

            //Maths<int> obj = new Maths<int>();
            //obj.Swap(ref x, ref y);

            //Console.WriteLine("After SWAP x = " +
            //                   x.ToString() + " y = " + y.ToString()); ;


            //string s1 = "Hello";
            //string s2 = "World";
            //Console.WriteLine("Before SWAP s1 = " +
            //                    s1 + " s2 = " +s2);

            //Maths<string> obj1 = new Maths<string>();
            //obj1.Swap(ref s1, ref s2);

            //Console.WriteLine("After SWAP s1 = " +
            //                      s1 + " s2 = " + s2);


            #endregion
            
            #region Generic List

            //List<Emp> arr = new List<Emp>();
            //arr.Add(e1);
            //arr.Add(e2);
            //arr.Add(e3);

            //for (int i = 0; i < arr.Count; i++)
            //{
            //    Emp emp = arr[i];
            //    Console.WriteLine(emp.Name);
            //}

            #endregion

            #region Generic Stack
            //Stack<Emp> arr = new Stack<Emp>();
            //arr.Push(e1);
            //arr.Push(e2);
            //arr.Push(e3);

            //foreach (Emp emp in arr)
            //{
            //    Console.WriteLine(emp.Name);
            //}
            #endregion

            #region Generic Queue
            //Queue<Emp> arr = new Queue<Emp>();
            //arr.Enqueue(e1);
            //arr.Enqueue(e2);
            //arr.Enqueue(e3);

            //foreach (Emp emp in arr)
            //{
            //    Console.WriteLine(emp.Name);
            //}

            #endregion

             #region Generic Dictionary
                //Dictionary<int, Emp> arr = new Dictionary<int, Emp>();
                //arr.Add(e1.No, e1);
                //arr.Add(e2.No, e2);
                //arr.Add(e3.No, e3);


                //Emp emp = arr[21];
                //Console.WriteLine(emp.Name);
                #endregion

            Console.ReadLine();
        }

        #region Generic Maths Class
        public class Maths<T>
        {
            public void Swap(ref T x, ref T y)
            {
                T z = x;
                x = y;
                y = z;
            }
        }
        #endregion

        #region Normal Maths Class
        //public class Maths
        //{
        //    public void Swap(ref int x ,ref int y)
        //    {
        //        int z = x;
        //        x = y;
        //        y = z;
        //    }

        //    public void Swap(ref string x, ref string y)
        //    {
        //        string z = x;
        //        x = y;
        //        y = z;
        //    }
        //}

        #endregion

        #region Emp Class
        public class Emp
        {
            private int _No;
            private string _Name;
            private string _Address;

            public string Address
            {
                get { return _Address; }
                set { _Address = value; }
            }

            public string Name
            {
                get { return _Name; }
                set { _Name = value; }
            }

            public int No
            {
                get { return _No; }
                set { _No = value; }
            }

        }
        #endregion
    }
}
