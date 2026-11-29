using Microsoft.Data.SqlClient;

namespace _001DemoDB
{
    internal class Program
    {
        static void Main(string[] args)
        {
            string connectionString = 
                "Server = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = SDB;";

            SqlConnection con = new SqlConnection(connectionString);
            con.Open();

            SqlCommand cmd = new SqlCommand("select * from Emp", con);

            SqlDataReader reader = cmd.ExecuteReader();

            List<Emp> emps = new List<Emp>();
            while (reader.Read())
            {
                Emp emp = new Emp();
                emp.No = Convert.ToInt32(reader["No"]);
                emp.Name = reader["Name"].ToString();
                emp.Address = reader["Address"].ToString();

                emps.Add(emp);
            }

            con.Close();


            foreach (var item in emps)
            {
                Console.WriteLine(item.No + item.Name + item.Address);
            }

            Console.ReadLine();
        }
    }

    public class Emp
    {
        public int No { get; set; }
        public string Name { get; set; }
        public string Address { get; set; }
    }
}
