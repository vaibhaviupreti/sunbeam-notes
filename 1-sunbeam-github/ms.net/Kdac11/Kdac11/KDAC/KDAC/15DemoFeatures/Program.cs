
using System.Collections;
using System.Diagnostics;
using System.Diagnostics.SymbolStore;
using System.Linq.Expressions;

namespace _15DemoFeatures
{
    public delegate bool MyDelegate(int i);

    //public delegate P MyDelegate<P,Q>(Q i);
    internal class Program
    {
        static void Main(string[] args)
        {
            #region Partial Class
            //Maths obj = new Maths();
            #endregion

            #region NUllable Type
            //object obj = null;

            ////int? salary = null;
            ////int? salary = 100;

            //Nullable<int> salary = null;

            //Console.WriteLine(salary.HasValue);
            #endregion

            #region var | Implicit Type
            //int i = 100;
            //object obj = i;
            //int j = obj;

            //var v = 100;
            //v = "abcd";//Err here

            //object obj = new Maths();

            //Console.WriteLine("choice pls");
            //int choice = Convert.ToInt32(Console.ReadLine());
            //var v = GetMeSomething(choice);
            #endregion

            #region Object Initializer
            ////Emp emp = new Emp();
            ////emp.No = 1;
            ////emp.Name = "ABC";
            ////emp.Address = "Pune";

            //Emp emp = 
            //    new Emp() { No = 1, Name = "abc", Address="pune"  };
            #endregion

            #region Using Collection Initializer
            ////List<Emp> emps = new List<Emp>() 
            //var emps = new List<Emp>()
            //{
            //    new Emp() { No =11  , Name = "abc1", Address = "pune1"  } ,
            //    new Emp() { No =12  , Name = "abc2", Address = "pune2"  } ,
            //    new Emp() { No =13  , Name = "abc3", Address = "pune3"  } ,
            //    new Emp() { No =14  , Name = "abc4", Address = "pune4"  } 
            //};

            //foreach (var emp in emps)
            //{
            //    Console.WriteLine(emp.Name);
            //}
            #endregion

            #region Object Initializer

            #region Demo 1

            //var v = new  { No = 1, Name = "abc", Address = "pune" };
            ////Console.WriteLine(v.Name);
            //Console.WriteLine(v.GetType());

            //var v1 = new { No = 1, Name = "abc", Address = "pune" };
            ////Console.WriteLine(v1.Name);
            //Console.WriteLine(v1.GetType());
            #endregion

            #region Demo 2

            //var v = new { No = 1, Name = "abc", Address = "pune" };
            //Console.WriteLine(v.GetType());

            //var v1 = new { No = "fhhf", Name = "xyz", Address = 55 };
            //Console.WriteLine(v1.GetType());
            #endregion

            #region Demo 3

            //var v = new { No = 1, Name = "abc", Address = "pune" };
            //Console.WriteLine(v.GetType());

            ////v.Name = "xyz"; //Anonymous object content is readyonly


            //var v1 = new { No = 1, Address = "pune", Name = "abc" };
            //Console.WriteLine(v1.GetType());

            #endregion

            #endregion

            #region Extension Method
            ////String str = new String(new char['a','b','c']); 
            //string str = "abc";

            ////bool result = MyExtension.CheckForValidEMailID(str, 100);
            //bool result = str.CheckForValidEMailID(100);
            //Console.WriteLine(result);

            //int[] arr = new int[] { 10, 20, 30, 40 };
            #endregion

            #region Expression Tree Concept

            ////MyDelegate pointer = new MyDelegate(Check);

            ////MyDelegate pointer =  delegate (int i)
            ////                        {
            ////                            return i > 10;
            ////                        };

            ////MyDelegate pointer =  (i)=>
            ////                        {
            ////                            return i > 10;
            ////                        };

            ////384 : Create, Compile, Execute Expression Tree
            ////Func<int, bool> pointer = (i) =>
            ////                            {
            ////                                return i > 10;
            ////                            };


            ////1: Create an Expression Tree
            //Expression< Func<int, bool>> tree = (i) => i > 10;

            ////2: Compile an Expression Tree into Machine Code
            //Func<int, bool> pointer = tree.Compile();


            //Stopwatch sw = new Stopwatch();

            //sw.Start();
            ////bool result = Check(20);  //Normal Call
            ////bool result = pointer(20); //Via MyDelegate
            ////bool result = pointer(20); //Via Anonymous Method+MyDelegate

            //bool result = pointer(20); 


            //sw.Stop();

            //Console.WriteLine(result);
            //Console.WriteLine("Time taken = " + sw.ElapsedTicks);
            #endregion

            #region Example Data Collection

            List<Dept> depts = new List<Dept>() 
            {
                 new Dept(){ DNo = 10, DName = "IT" },
                 new Dept(){ DNo = 20, DName = "Finance" },
                 new Dept(){ DNo = 30, DName = "Marketing" }
            };

            List<Emp> emps = new List<Emp>()
            {
                new Emp(){ No = 11, Name = "Saurabh", Address = "Pune", DNo = 10 },
                new Emp(){ No = 12, Name = "Aditya", Address = "Nagar", DNo = 10 },
                new Emp(){ No = 13, Name = "Abhijeet", Address = "Latur", DNo = 10 },
                new Emp(){ No = 14, Name = "Akansksha", Address = "Vardha" , DNo = 20},
                new Emp(){ No = 15, Name = "Ishwari", Address = "Yavatmal" , DNo = 20},
                new Emp(){ No = 16, Name = "Shraddha", Address = "Sangli" , DNo = 30},
                new Emp(){ No = 17, Name = "Rohit", Address = "Buldhana" , DNo = 30},
                new Emp(){ No = 18, Name = "Bhagyashri", Address = "Pune" , DNo = 30}
            };



            #endregion

            #region Routine Search Using If + ForEach

            //Console.WriteLine("Enter Character To Search in Address:");
            //string filter = Console.ReadLine();

            //List<Emp> result = new List<Emp>();

            //foreach (var emp in emps)
            //{
            //    if (emp.Address.ToLower().Contains(filter.ToLower()))
            //    {
            //        result.Add(emp);
            //    }
            //}
            #endregion

            #region How LINQ is presented internally 


            //Console.WriteLine("Enter Character To Search in Address:");
            //string filter = Console.ReadLine();

            //var result = (from emp in emps
            //              where emp.Address.ToLower().Contains(filter.ToLower())
            //              select emp);//.ToList();


            //var result1 = emps.Where(emp => 
            //                    {
            //                        return emp.Address.ToLower().Contains(filter.ToLower()); 
            //                    })
            //                .Select(emp => { return emp; });
            #endregion

            #region Differed | Lazy | Delayed Execution Of LINQ


            //Console.WriteLine("Enter Character To Search in Address:");
            //string filter = Console.ReadLine();

            //var result = (from emp in emps
            //              where emp.Address.ToLower().Contains(filter.ToLower())
            //              select emp);

            //emps.Add(new Emp() { No = 99, Name = "Hitesh", Address = "Pune" });

            //Console.WriteLine("-------------------------------");
            //Console.WriteLine("Result ");

            //foreach (var emp in result)
            //{
            //    Console.WriteLine(emp.Name + " - " + emp.Address);
            //}

            #endregion

            #region Select Only Name from Emp Collection
            //Console.WriteLine("Enter Character To Search in Address:");
            //string filter = Console.ReadLine();

            //var result = (from emp in emps
            //              where emp.Address.ToLower().Contains(filter.ToLower())
            //              select emp.Name);


            //Console.WriteLine("-------------------------------");
            //Console.WriteLine("Result ");

            //foreach (string name in result)
            //{
            //    Console.WriteLine(name );
            //} 
            #endregion

            #region Select No, Name from Emp Collection into ResultHolder


            //Console.WriteLine("Enter Character To Search in Address:");
            //string filter = Console.ReadLine();

            //var result = (from emp in emps
            //              where emp.Address.ToLower().Contains(filter.ToLower())
            //              select new ResultHolder() { ENo = emp.No, EName = emp.Name });
            //              //select emp.No, emp.Name); //this line is invalid


            //Console.WriteLine("-------------------------------");
            //Console.WriteLine("Result ");

            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.ENo + " - " + item.EName);
            //}


            #endregion

            #region Select No, Name from Emp Collection into Anonymous Type


            //Console.WriteLine("Enter Character To Search in Address:");
            //string filter = Console.ReadLine();

            //var result = (from emp in emps
            //              where emp.Address.ToLower().Contains(filter.ToLower())
            //              select new { ENo = emp.No, EName = emp.Name }).ToList();


            //Console.WriteLine("-------------------------------");
            //Console.WriteLine("Result ");

            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.ENo + " - " + item.EName);
            //}


            #endregion

            #region Combine Collections for Query / Result
            //var result = from emp in emps
            //             from dept in depts
            //             where emp.DNo == dept.DNo
            //             select new { EName = emp.Name, DName = dept.DName };


            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.EName + " - " + item.DName);
            //} 
            #endregion

            #region Filter the Result - Further

            //var result = (from emp in emps
            //              from dept in depts
            //              where emp.DNo == dept.DNo
            //              select new
            //              {
            //                  EName = emp.Name,
            //                  DName = dept.DName,
            //                  DNo = dept.DNo
            //              }).Where((a)=> { return a.DNo < 30; })
            //                .Where((a) => { return a.EName.StartsWith("A"); });


            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.EName + " - " + item.DName + " - " + item.DNo);
            //}

            #endregion

            #region Partial Methods
            //Test test = new Test();
            #endregion

            #region Dynamic Type

            //Console.WriteLine("1: Emp, 2: Dept");
            //int choice = Convert.ToInt32(Console.ReadLine());

            //Factory factory = new Factory();

            //dynamic obj = factory.GetMeSomething(choice);

            //Console.WriteLine(obj.GetEmpDetails());
            //Console.WriteLine(obj.JFGGFFFYT363636());

            ////var obj = factory.GetMeSomething(choice);

            ////if (obj is Emp)
            ////{
            ////    Emp emp = (Emp)obj;
            ////    Console.WriteLine(emp.GetEmpDetails());
            ////}
            ////else if (obj is Dept)
            ////{
            ////    Dept dept = (Dept)obj;
            ////    Console.WriteLine(dept.GetDeptDetails());
            ////}
            #endregion

            #region Optional + Named Parameter
            //Print(10, "Sachin", "Mumbai");
            //Print(10, "Sachin");
            //Print(20);
            //Print(20, address: "Chennai");
            //Print(20, address: "Chennai", name : "msd");
            #endregion

            #region Iterator
            //Week week = new Week();

            //foreach (string day in week)
            //{
            //    Console.WriteLine(day);
            //}
            #endregion


            Console.ReadLine();
        }

        public static void Print(int no, string name = "Virat", string address = "Pune")
        {
            Console.WriteLine("No = " + no + " Name =  " + name + " Address = " + address);
        }
        
        //public static bool Check(int i)
        //{
        //    return i > 10;
        //}

        public static object GetMeSomething(int choice)
        {
            if (choice == 1)
            {
                return 100;
            }
            else if (choice == 2)
            {
                return new Maths();
            }
            else
            {
                return "abcd";
            }
        }
    }

    public class Week : IEnumerable
    {
        private string[] days = new string[] { "Mon", "Tue", "Wed", "Thur", "Fri" };

        public IEnumerator GetEnumerator()
        {
            for (int i = 0; i < days.Length; i++)
            {
                yield return days[i];
            }
        }
    }

    public class ResultHolder
    {
        public int ENo { get; set; }
        public string EName { get; set; }
    }

    public static class MyExtension 
    {
        public static bool CheckForValidEMailID(this string str, int i)
        {
            //SOme logic here
            return true;
        }
    }

    public class Emp
    {
        #region Property Like Java | C++
        //private int _No;

        //public int Get_No()
        //{
        //    return _No;
        //}
        //public void Set_No(int no)
        //{
        //    _No = no;
        //}
        #endregion

        #region Property Syntax In C#
        //private int _No;

        //public int No
        //{
        //    get { return _No; }
        //    set { _No = value; }
        //}
        #endregion

        #region Auto Property
        public int No { get; set; }
        public string Name { get; set; }
        public string Address { get; set; }
        public int DNo { get; set; }
        #endregion

        public string GetEmpDetails()
        {
            return Name + Address;
        }
    }

    public class Dept
    {
        public int DNo { get; set; }
        public string DName { get; set; }

        public string GetDeptDetails()
        {
            return DNo + DName;
        }
    }

    public class Factory
    {
        public object GetMeSomething(int choice)
        {
            if (choice == 1)
            {
                return new Emp() { Name = "jayesh", Address = "pune" };
            }
            else
            {
                return new Dept() { DNo = 10, DName = "IT" };
            }
        }
    }
}
