using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Data.SqlClient;

namespace ConsoleAppForDb
{
    internal class Program
    {
        static void Main(string[] args)
        {
            //string connectionString = "Server=(LocalDB)\\MSSQLLocalDB;Integrated Security=True;database=sunbeamdb;";
            string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB; Initial Catalog=sunbeamdb; Integrated Security=True";


            SqlConnection con = new SqlConnection(connectionString);
            con.Open();

            SqlCommand cmd = new SqlCommand("SELECT * FROM Emp", con);

            SqlDataReader reader = cmd.ExecuteReader();

            List<Emp> emps = new List<Emp>();
            while (reader.Read()) {
                Emp emp = new Emp();
                emp.Id = Convert.ToInt32(reader["Id"]);
                emp.Name = reader["Name"].ToString();
                emp.Address = reader["Address"].ToString();
                emps.Add(emp);
            }
            con.Close();

            foreach(var item in emps)
            {
                Console.WriteLine($"{item.Id} {item.Name} {item.Address}");
            }
            Console.ReadLine();
        }
    }

    public class Emp
    {
        public int Id { get; set; }
        public string Name { get; set; }
        public string Address { get; set; }
    }
}
