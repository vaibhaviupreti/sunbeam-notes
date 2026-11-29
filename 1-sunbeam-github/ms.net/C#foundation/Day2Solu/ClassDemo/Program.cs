namespace ClassDemo
{

    class Person
    {
        /*private int age;
        private string name;*/

        //auto-implemented property
        //public int Age { get; set; }

        private int _age;

        public int Age
        {
            get { return _age; }
            set { if (value < 0)
                    value = 0;
                
                _age = value; }
        }

        private string _name;

        public string Name
        {
            get { return _name; }
            set { 
               
                _name = value; }
        }

        public Person():this(0,"kk")
        {
            Console.WriteLine("Person()");
            this.Age = 0;
            this.Name = "unkonwn";

        }

        public Person(int age, string name)
        {
            this._age = age;
            this._name = name;
        }

        public Person(string name)
        {
            _name = name;
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
             Person person = new Person() { Name="riya",Age = 23};
             Console.WriteLine("Name:{0}  Age:{1}",person.Name,person.Age);
            /*Person p1 = new Person
            {
                Name = "kk",
                Age = 23
            };*/
        }
    }
}
