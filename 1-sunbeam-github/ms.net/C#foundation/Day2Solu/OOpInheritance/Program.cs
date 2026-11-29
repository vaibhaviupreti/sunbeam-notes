namespace OOpInheritance
{

       class Person
    {
        private int _age;

        public int Age
        {
            get { return _age; }
            set { _age = value; }
        }

        private string _name;

        public string Name
        {
            get { return _name; }
            set { _name = value; }
        }

        public Person():this(0,"unkonwn")
        {

        }
        public Person(int age,string name)
        {
            this.Age = age;
            this.Name = name;
        }
        public virtual void Display()
        {
            Console.WriteLine($"Age:{Age} Name:{Name}");
        }

    }

    class Emp: Person
    {
        private int _empid;

        public int Empid
        {
            get { return _empid; }
            set { _empid = value; }
        }

        private double _salary;

        public double Salary
        {
            get { return _salary; }
            set { _salary = value; }
        }

        public Emp(string name,int age,int empid,double sal):base(age,name)
        {
            this.Empid = empid;
            this.Salary = sal;
        }
        public override void Display()
        {
            base.Display();
            Console.WriteLine($"Empid:{Empid} salary:{Salary}");
        }

    }
    internal class Program
    {
        static void Main(string[] args)
        {
            Person p = new Emp("Riya", 23, 1, 30000);
            p.Display();
        }
    }
}
