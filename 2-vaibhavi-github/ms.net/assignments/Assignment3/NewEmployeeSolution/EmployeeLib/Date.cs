using System;

namespace EmployeeLib
{
    public class Date
    {
        public int Day { get; set; }
        public int Month { get; set; }
        public int Year { get; set; }

        public Date()
        {
            Day = 1;
            Month = 1;
            Year = 2000;
        }

        public Date(int day, int month, int year)
        {
            Day = day;
            Month = month;
            Year = year;
        }

        public void AcceptDate()
        {
            Console.Write("Enter Day: ");
            Day = int.Parse(Console.ReadLine());
            Console.Write("Enter Month: ");
            Month = int.Parse(Console.ReadLine());
            Console.Write("Enter Year: ");
            Year = int.Parse(Console.ReadLine());
        }

        public void PrintDate()
        {
            Console.WriteLine($"{Day}/{Month}/{Year}");
        }

        public bool IsValid()
        {
            return Day > 0 && Day <= 31 && Month > 0 && Month <= 12 && Year > 1900;
        }

        public override string ToString()
        {
            return $"{Day}/{Month}/{Year}";
        }

        public static int CalculateAge(Date birthDate)
        {
            DateTime today = DateTime.Today;
            int age = today.Year - birthDate.Year;
            if (today.Month < birthDate.Month || (today.Month == birthDate.Month && today.Day < birthDate.Day))
                age--;
            return age;
        }
    }
}
