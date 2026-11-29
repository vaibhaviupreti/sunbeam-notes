using System;

namespace EmployeeLib
{
    public enum DepartmentType { HR, Finance, IT, Admin, Support }

    public class Employee : Person
    {
        private static int count = 1;

        public int Id { get; private set; }
        public double Salary { get; set; }
        public string Designation { get; protected set; }
        public DepartmentType Dept { get; set; }

        public Employee()
        {
            Id = count++;
            Designation = "Employee";
        }

        public Employee(double salary, string designation, DepartmentType dept)
        {
            Id = count++;
            Salary = salary;
            Designation = designation;
            Dept = dept;
        }

        public override void Accept()
        {
            base.Accept();
            Console.Write("Enter Salary: ");
            Salary = double.Parse(Console.ReadLine());

            Console.Write("Enter Department (HR/Finance/IT/Admin/Support): ");
            Dept = (DepartmentType)Enum.Parse(typeof(DepartmentType), Console.ReadLine(), true);
        }

        public override void Print()
        {
            base.Print();
            Console.WriteLine($"ID: {Id}");
            Console.WriteLine($"Salary: {Salary}");
            Console.WriteLine($"Designation: {Designation}");
            Console.WriteLine($"Department: {Dept}");
        }

        public override string ToString()
        {
            return base.ToString() + $", ID: {Id}, Salary: {Salary}, Designation: {Designation}, Dept: {Dept}";
        }
    }
}
