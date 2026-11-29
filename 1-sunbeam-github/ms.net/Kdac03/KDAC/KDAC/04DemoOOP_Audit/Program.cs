namespace _04DemoOOP_Audit
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Database database = new SQLServer();
            database.DoInsert();
            Console.ReadLine();
        }
    }

    public class Logger
    {
        private static Logger logger = new Logger();
        private Logger()
        {
            
        }
        public static Logger CurrentLogger
        {
            get { return logger;}
        }
        public void Log(string message)
        {
            Console.WriteLine("Logged at " + DateTime.Now.ToString()    
                + " - " + message);
        }
    }

    public abstract class Database
    {
        public void DoInsert()
        {
            Insert();
            Logger.CurrentLogger.Log("Insert done in " + GetDBName());
        }

        public void DoUpdate()
        {
            Update();
            Logger.CurrentLogger.Log("Update done in " + GetDBName());
        }

        public void DoDelete()
        {
            Delete();
            Logger.CurrentLogger.Log("Delete done in " + GetDBName());
        }
        protected abstract string GetDBName();
        protected abstract void Insert();
        protected abstract void Update();
        protected abstract void Delete();
    }

    public class SQLServer : Database
    {
        protected override string GetDBName()
        {
            return "SQL Server";
        }
        protected override void Insert()
        {
            Console.WriteLine("Insert Done in SQL Server");
        }

        protected override void Update()
        {
            Console.WriteLine("Update Done in SQL Server");
        }

        protected override void Delete()
        {
            Console.WriteLine("Delete Done in SQL Server");
        }
    }

    public class Oracle: Database
    {
        protected override string GetDBName()
        {
            return "Oracle";
        }
        protected override void Insert()
        {
            Console.WriteLine("Insert Done in Oracle Server");
        }

        protected override void Update()
        {
            Console.WriteLine("Update Done in Oracle Server");
        }

        protected override void Delete()
        {
            Console.WriteLine("Delete Done in Oracle Server");
        }
    }
}
