using System.Reflection;
using System.Xml.Linq;

namespace StructDemo
{
    struct Student
    {
        private string _name;
        private bool _gender;
        private int _age;
        private int _std;
        private char _div;
        private double _marks;


        public Student()
        {
            this._name = "Amruta";
            this._gender = true;
            this._age = 20;
            this._std = 5;
            this._div = 'A';
            this._marks = 80.77;

        }
        public Student(string name, bool gender, int age, int std, char div, double marks)
        {
            this._name = name;
            this._gender = gender;
            this._age = age;
            this._std = std;
            this._div = div;
            this._marks = marks;
        }

        public void SetAge(int age)
        {
            this._age = age;
        }
        public int GetAge()
        {
            return _age;
        }

        public void SetName(string name)
        {
            this._name = name;
        }
        public string GetName()
        {
            return _name;
        }
        public void SetGender(bool gender)
        {
            this._gender = gender;
        }
        public bool GetGender()
        {
            return _gender;
        }
        public void SetStd(int std)
        {
            this._std = std;
        }
        public int GetStd()
        {
            return _std;
        }
        public void SetDiv(char div)
        {
            this._div = div;
        }
        public char GetDiv()
        {
            return _div;
        }
        public void SetMarks(double marks)
        {
            this._marks = marks;
        }
        public double GetMarks()
        {
            return _marks;
        }
        public void AcceptDetails()
        {
            Console.Write("Enter Name: ");
            _name = Console.ReadLine();
            Console.Write("Enter Gender (true for Male, false for Female): ");
            _gender = Convert.ToBoolean(Console.ReadLine());
            Console.Write("Enter Age: ");
            _age = Convert.ToInt32(Console.ReadLine());
            Console.Write("Enter Standard: ");
            _std = Convert.ToInt32(Console.ReadLine());
            Console.Write("Enter Division: ");
            _div = Convert.ToChar(Console.ReadLine());
            Console.Write("Enter Marks: ");
            _marks = Convert.ToDouble(Console.ReadLine());
        }

        // PrintDetails method
        public void PrintDetails()
        {
            Console.WriteLine("Name: " + _name);
            Console.WriteLine("Gender: " + (_gender ? "Male" : "Female"));
            Console.WriteLine("Age: " + _age);
            Console.WriteLine("Standard: " + _std);
            Console.WriteLine("Division: " + _div);
            Console.WriteLine("Marks: " + _marks);
        }
    }

    internal class Program
    {
        static void Main(string[] args)
        {
            Student s1 = new Student();
            s1.PrintDetails();

            Student s3 = new Student();
            s3.AcceptDetails();
            s3.PrintDetails();
        }
    }
}

