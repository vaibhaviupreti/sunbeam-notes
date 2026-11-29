using System;

namespace EmployeeLib
{
    public class WageEmp : Employee
    {
        public int Hours { get; set; }
        public int Rate { get; set; }

        public WageEmp()
        {
            Designation = "Wage";
        }

        public override void Accept()
        {
            base.Accept();
            Console.Write("Enter Hours: ");
            Hours = int.Parse(Console.ReadLine());

            Console.Write("Enter Rate per hour: ");
            Rate = int.Parse(Console.ReadLine());
        }

        public override void Print()
        {
            base.Print();
            Console.WriteLine($"Hours: {Hours}");
            Console.WriteLine($"Rate: {Rate}");
            Console.WriteLine($"Total Pay: {Hours * Rate}");
        }

        public override string ToString()
        {
            return base.ToString() + $", Hours: {Hours}, Rate: {Rate}, Total Pay: {Hours * Rate}";
        }
    }
}
