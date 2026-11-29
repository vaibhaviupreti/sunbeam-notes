using College.StudentInfo;
using School.StudentInfo;
namespace College.StudentInfo
{
   public class Student()
    {
        public void Show()
        {
            Console.WriteLine("It is a College.StudentInfo namespace method ");
        }
    }
    
}

namespace School.StudentInfo
{
    public class Student()
    {
        public void Show()
        {
            Console.WriteLine("It is a School.StudentInfo namespace method ");
        }
    }

}

namespace Demo
{
    internal class program
    {
        public static void Main(string[]args)
        {
            College.StudentInfo.Student s1=new College.StudentInfo.Student();
            s1.Show();

            School.StudentInfo.Student s2= new School.StudentInfo.Student();
            s2.Show();

        }
    }
}
