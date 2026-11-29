using TelerikThirdParty;
using LoggersLib;
namespace _09DemoOOPEventDelegates_Audit
{
    internal class Program
    {
        static void Main(string[] args)
        {
            //OUR CODE
            Database database = new SQLServer();
            LogDelegate pointer1 = new LogDelegate(Send_Log_Over_EMail);
            //LogDelegate pointer2 = new LogDelegate(ConsoleLogger.CurrentLogger.Log);
            LogDelegate pointer2 = new LogDelegate(FileLogger.CurrentLogger.Log);
            //Convey the event details to CLR:
            database.OnInsert += pointer1;
            database.OnUpdate += pointer2;

            database.DoInsert();
            database.DoUpdate();

            Console.ReadLine();
        }
        public static void Send_Log_Over_EMail(string message)
        {
            //EMail send - like logic
            Console.WriteLine("Log sent over email is : " + message );
        }
    }
}
