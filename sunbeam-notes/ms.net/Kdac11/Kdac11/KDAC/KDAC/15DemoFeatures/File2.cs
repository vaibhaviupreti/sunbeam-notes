using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace _15DemoFeatures
{
    //Written By Developer B
    public partial class Maths
    {
        public int Sub(int x, int y)
        { return x - y; }

        //public int Add(int x, int y)
        //{ return x + y; }
    }

    //FILE 2
    public partial class Test
    {
        partial void DoSomething(string message)
        {
            Console.WriteLine(message);
        }
    }

    public partial class Customer
    {
        partial void Validate(string propertyName,
                              object propertyValue, Type propertyType)
        {
            //Validation logic for all properties here 
        }
    }
}
