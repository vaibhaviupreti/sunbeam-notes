using Connector;



namespace DataBaseList
{
    class MongoDBData
    {
        public void Save()
        {
            DataConnector d = new DataConnector();
            d.Open();

            Console.WriteLine("Mongodb:data is saved");
        }
    }
}

namespace A
{
    public class D
    {

    }
    namespace B
    {
        public class C
        {

        }
    }

}

namespace demo2
{
    internal class Program
    {
        static void Main(string[] args)
        {
            DataBaseList.MongoDBData mongodb = new DataBaseList.MongoDBData();
            mongodb.Save();



        }
    }
}

