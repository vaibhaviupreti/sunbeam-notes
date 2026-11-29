using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace _15DemoFeatures
{
    //Written By Developer A
    public partial class Maths
    {
        public int Add(int x , int y)
        { return x + y; }
    }

    //FILE 1
    public partial class Test
    {
        partial void DoSomething(string message);
        public Test()
        {
            DoSomething("abcd");
        }
    }

    //Auto Generated
    public partial class Customer 
    {
        partial void Validate(string propertyName, 
                              object propertyValue, Type propertyType);
        private int _Age;

        private string _Name;

        public string Name
        {
            get { return _Name; }
            set 
            {
                Validate("Name", value, typeof(string));
                _Name = value; 
            }
        }

        public int Age
        {
            get { return _Age; }
            set 
            {
                Validate("Age", value, typeof(int));
                _Age = value; 
            }
        }

    }


}
