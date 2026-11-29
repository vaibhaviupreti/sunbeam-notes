using System;

namespace EmployeeLib
{
    public class Manager : Employee
    {
        public double Bonus { get; set; }

        public Manager()
        {
            Designation = "Manager";
        }

        public override void Accept()
        {
            base.Accept();
            Console.Write("Enter Bonus: ");
            Bonus = double.Parse(Console.ReadLine());
        }

        public override void Print()
        {
            base.Print();
            Console.WriteLine($"Bonus: {Bonus}");
        }

        public override string ToString()
        {
            return base.ToString() + $", Bonus: {Bonus}";
        }
    }
}
