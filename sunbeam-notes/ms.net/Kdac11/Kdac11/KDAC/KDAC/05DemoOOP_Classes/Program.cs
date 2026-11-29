namespace _05DemoOOP_Classes
{
    internal class Program
    {
        static void Main(string[] args)
        {
             Emp emp = new Emp();
            //emp.Set_No(20);
            //Console.WriteLine(emp.Get_No());

            emp.No = 20;
            Console.WriteLine(emp.No);
            Console.ReadLine();
        
        }

    }


    //public class Emp
    //{
    //    private int _No;

    //    public void Set_No(int no)
    //    {
    //        if (no < 100)
    //        {
    //            _No = no;
    //        }
    //    }

    //    public int Get_No() 
    //    {
    //        return _No; 
    //    }
    //}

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
}
