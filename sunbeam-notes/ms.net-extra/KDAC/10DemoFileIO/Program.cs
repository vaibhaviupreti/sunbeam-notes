using System.IO;
using System.Runtime.Serialization.Formatters.Binary;
namespace _10DemoFileIO
{
    internal class Program
    {
        static void Main(string[] args)
        {
            #region File Write
            //Console.WriteLine("Enter Something");
            //string data = Console.ReadLine();

            //string path = "D:\\KDAC_Demos\\test.txt";
            //FileStream fs = null;

            //if (File.Exists(path))
            //{
            //    fs = new FileStream(path, FileMode.Append, FileAccess.Write);
            //}
            //else
            //{
            //    fs = new FileStream(path, FileMode.Create, FileAccess.Write);
            //}

            //StreamWriter writer = new StreamWriter(fs);
            //writer.WriteLine(data);

            //writer.Close();
            //fs.Close();
            #endregion

            #region File Read
            //string path = "D:\\KDAC_Demos\\test.txt";
            //FileStream fs = null;

            //if (File.Exists(path))
            //{
            //    fs = new FileStream(path, FileMode.Open, FileAccess.Read);
            //    StreamReader streamReader = new StreamReader(fs);
            //    string entireDataFromFile =  streamReader.ReadToEnd();
            //    Console.WriteLine(entireDataFromFile);
            //    streamReader.Close();
            //    fs.Close();
            //}
            //else
            //{
            //    Console.WriteLine("File does not exist!");
            //}
            #endregion

            #region Object Write
            //Emp emp = new Emp();

            //Console.WriteLine("Enter No");
            //emp.No = Convert.ToInt32(Console.ReadLine());

            //Console.WriteLine("Enter Name");
            //emp.Name = Console.ReadLine();

            //Console.WriteLine("Enter Address");
            //emp.Address = Console.ReadLine();

            //string path = "D:\\KDAC_Demos\\testdata.txt";
            //FileStream fs = null;

            //if (File.Exists(path))
            //{
            //    fs = new FileStream(path, FileMode.Append, FileAccess.Write);
            //}
            //else
            //{
            //    fs = new FileStream(path, FileMode.Create, FileAccess.Write);
            //}

            //BinaryFormatter binaryFormatter = 
            //    new BinaryFormatter();

            //binaryFormatter.Serialize(fs, emp);

            //fs.Close();
            #endregion

            #region Object Read

            //string path = "D:\\KDAC_Demos\\testdata.txt";
            //FileStream fs = null;

            //if (File.Exists(path))
            //{
            //    fs = new FileStream(path, FileMode.Open, FileAccess.Read);
            //    BinaryFormatter binaryFormatter =
            //             new BinaryFormatter();

            //    object obj =  binaryFormatter.Deserialize(fs);

            //    if (obj is Emp)
            //    {
            //        Emp emp = (Emp)obj;
            //        Console.WriteLine(emp.GetDetails());
            //    }

            //    fs.Close();
            //}
            //else
            //{
            //    Console.WriteLine(  "File not found!");
            //}

          
            #endregion

            Console.ReadLine();
        }
    }

    [Serializable]
    public class Emp
    {
        private int _No;
        private string _Name;
        private string _Address;

        [NonSerialized]
        private string _Password = "abc#123";

        public string Address
        {
            get { return _Address; }
            set { _Address = value; }
        }

        public string Name
        {
            get { return _Name; }
            set { _Name = value; }
        }

        public int No
        {
            get { return _No; }
            set { _No = value; }
        }

        public string GetDetails()
        {
            return No.ToString() + " - "+ Name + " - "  + Address;
        }


    }
}
