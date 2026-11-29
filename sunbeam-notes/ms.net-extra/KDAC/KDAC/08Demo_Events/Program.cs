namespace _08Demo_Events
{
    internal class Program
    {
        static void Main(string[] args)
        {
            //EventHandler pointer = new EventHandler(DBCode);
            MyDelegate Aditya = new MyDelegate(PartyAtAlankar);
            MyDelegate Pranav = new MyDelegate(PartyAtPyasa);

            //Button button1 = new Button();
            Person person = new Person();

            //button1.Text = "Click Me";
            person.Name = "Mayank";

            //button1.Click += pointer;
            person.ProposalRejected += Pranav;
            person.ProposalAccepted += Aditya;

            Console.WriteLine("Girl: Kya hai?");
            string proposalMessage = Console.ReadLine();

            person.Propose(proposalMessage);//user clicks on button

            Console.ReadLine();
        }

        public static void PartyAtAlankar()
        {
            Console.WriteLine(" PARTY!!!! ");
        }

        public static void PartyAtPyasa()
        {
            Console.WriteLine("SAD PARTY :( ");
        }
    }

    //public delegate void EventHandler(Object sender, EventArgs e);
    public delegate void MyDelegate();

    //public class Button
    public class Person
    { 
        //public event EventHandler Click
        public event MyDelegate ProposalAccepted;
        public event MyDelegate ProposalRejected;

        private string _Name;

        public string Name
        {
            get { return _Name; }
            set { _Name = value; }
        }

        public void Propose(string message)
        {
            if (message == "hi! i am from sunbeam") //Did user left click on button?
            {
                ProposalRejected(); /*Click(this, new EventArgs)*/
            }
            else
            {
                ProposalAccepted();
            }
        }

    }


}
