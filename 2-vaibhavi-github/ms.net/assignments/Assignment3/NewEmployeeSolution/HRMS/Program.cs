using System;
using EmployeeLib;

class Program
{
    static void Main()
    {
        Console.WriteLine("=== Test Employee Library ===\n");

        Employee e = new Employee();
        e.Accept();
        e.Print();

        Manager m = new Manager();
        m.Accept();
        m.Print();

        Supervisor s = new Supervisor();
        s.Accept();
        s.Print();

        WageEmp w = new WageEmp();
        w.Accept();
        w.Print();

        Console.WriteLine("\nAll done!");
        Console.ReadKey();
    }
}
