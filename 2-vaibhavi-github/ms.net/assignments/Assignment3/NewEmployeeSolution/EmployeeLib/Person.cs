using System;

namespace EmployeeLib
{
    public class Person
    {
        public string Name { get; set; }
        public bool Gender { get; set; } // true=Male, false=Female
        public Date Birth { get; set; }
        public string Address { get; set; }

        public int Age
        {
            get
            {
                return Date.CalculateAge(Birth);
            }
        }

        public Person()
        {
            Name = "";
            Gender = true;
            Birth = new Date();
            Address = "";
        }

        public Person(string name, bool gender, Date birth, string address)
        {
            Name = name;
            Gender = gender;
            Birth = birth;
            Address = address;
        }

        public virtual void Accept()
        {
            Console.Write("Enter Name: ");
            Name = Console.ReadLine();

            Console.Write("Enter Gender (M/F): ");
            string g = Console.ReadLine();
            Gender = g.ToUpper() == "M";

            Birth = new Date();
            Console.WriteLine("Enter Birth Date:");
            Birth.AcceptDate();

            Console.Write("Enter Address: ");
            Address = Console.ReadLine();
        }

        public virtual void Print()
        {
            Console.WriteLine($"Name: {Name}");
            Console.WriteLine($"Gender: {(Gender ? "Male" : "Female")}");
            Console.Write("Birth Date: ");
            Birth.PrintDate();
            Console.WriteLine($"Age: {Age}");
            Console.WriteLine($"Address: {Address}");
        }

        public override string ToString()
        {
            return $"{Name}, {(Gender ? "Male" : "Female")}, {Birth}, Age: {Age}, {Address}";
        }
    }
}
