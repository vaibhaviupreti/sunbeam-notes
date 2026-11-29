namespace TelerikThirdParty
{
    public delegate void LogDelegate(string message);
    public abstract class Database
    {
        public event LogDelegate OnInsert;
        public event LogDelegate OnUpdate;
        public event LogDelegate OnDelete;
        public void DoInsert()
        {
            Insert();
            OnInsert("Insert done in " + GetDBName());
        }

        public void DoUpdate()
        {
            Update();
            OnUpdate("Update done in " + GetDBName());
        }

        public void DoDelete()
        {
            Delete();
            OnDelete("Insert done in " + GetDBName());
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
    public class Oracle : Database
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
