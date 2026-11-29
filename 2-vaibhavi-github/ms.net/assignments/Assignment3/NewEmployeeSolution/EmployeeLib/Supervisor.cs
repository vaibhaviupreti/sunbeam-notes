using System;

namespace EmployeeLib
{
    public class Supervisor : Employee
    {
        public int Subordinates { get; set; }

        public Supervisor()
        {
            Designation = "Supervisor";
        }

        public override void Accept()
        {
            base.Accept();
            Console.Write("Enter number of subordinates: ");
            Subordinates = int.Parse(Console.ReadLine());
        }

        public override void Print()
        {
            base.Print();
            Console.WriteLine($"Subordinates: {Subordinates}");
        }

        public override string ToString()
        {
            return base.ToString() + $", Subordinates: {Subordinates}";
        }
    }
}
