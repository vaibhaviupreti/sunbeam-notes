using static System.Runtime.InteropServices.JavaScript.JSType;

namespace LoggersLib
{
    public class ConsoleLogger
    {
        private static ConsoleLogger logger = new ConsoleLogger();
        private ConsoleLogger()
        {

        }
        public static ConsoleLogger CurrentLogger
        {
            get { return logger; }
        }
        public void Log(string message)
        {
            Console.WriteLine("Logged at " + DateTime.Now.ToString()
                + " - " + message);
        }
    }

    public class FileLogger
    {
        private static FileLogger logger = 
            new FileLogger();
        private FileLogger()
        {

        }
        public static FileLogger CurrentLogger
        {
            get { return logger; }
        }
        public void Log(string message)
        {
            //string path = "D:\\KDAC_Demos\\log.txt";
            string path = "E:\\DAC\\2-vaibhavi-github\\dotnet\\practice\\ORM\\log.txt";
            FileStream fs = null;

            if (File.Exists(path))
            {
                fs = new FileStream(path, FileMode.Append, FileAccess.Write);
            }
            else
            {
                fs = new FileStream(path, FileMode.Create, FileAccess.Write);
            }

            StreamWriter writer = new StreamWriter(fs);
            writer.WriteLine("Logged at " + DateTime.Now.ToString()
                + " - " + message);

            writer.Close();
            fs.Close();

         
        }
    }
}
