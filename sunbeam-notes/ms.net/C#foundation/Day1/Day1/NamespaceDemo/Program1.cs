using Connector;

namespace Connector
{
    class DataConnector
    {
        public void Open()
        {
            Console.WriteLine("connection is opened");
        }
        public void Close()
        {
            Console.WriteLine("connection is closed");
        }
    }
}

namespace DataBaseList  //part 1
{
    class MysqlData
    {
        void Save()
        {
            DataConnector d = new DataConnector();
            d.Open();

            Console.WriteLine("Mysql:data is saved");
        }
    }
    class OrcalData
    {
        public void Save()
        {
            Console.WriteLine("Orcal:data is saved");
        }
    }
}
namespace Demo
{
    internal class Program1
    {
        DataBaseList.MysqlData sql = new DataBaseList.MysqlData();
    }
}

