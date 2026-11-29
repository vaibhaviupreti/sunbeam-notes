using Microsoft.Data.SqlClient;

namespace _000DemoMVC.Models
{
    public class SDBContext
    {
        public List<Emp> GetEmps()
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

            return emps;
        }
        public Emp GetEmp(int no)
        {
            List<Emp> emps = GetEmps();
            Emp empSearched = (from emp in emps
                               where emp.No == no
                               select emp).First();
            return empSearched;
        }
        public int UpdateEmp(Emp updatedEmp)
        {
            string connectionString =
         "Server = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = SDB;";

            SqlConnection con = new SqlConnection(connectionString);
            con.Open();

            //string queryText ="update Emp set Name = '" + updatedEmp.Name + "', Address = '"+ updatedEmp.Address  + "' where No = " + updatedEmp.No;

            string queryFormat = "update Emp set Name = '{0}', Address = '{1}' where No = {2}";

            string queryText = string.Format(queryFormat, updatedEmp.Name, updatedEmp.Address, updatedEmp.No);


            SqlCommand cmd = new SqlCommand(queryText, con);

            int rowsAffected = cmd.ExecuteNonQuery();

            con.Close();
            return rowsAffected;
        }
        public int AddEmp(Emp emp)
        {
            string connectionString =
         "Server = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = SDB;";

            SqlConnection con = new SqlConnection(connectionString);
            con.Open();
            string queryFormat =
                "insert into Emp(Name, Address) values('{0}', '{1}');";

            string queryText =
                string.Format(queryFormat, emp.Name, emp.Address);


            SqlCommand cmd = new SqlCommand(queryText, con);

            int rowsAffected = cmd.ExecuteNonQuery();

            con.Close();
            return rowsAffected;
        }
        public int RemoveEmp(int no)
        {
            string connectionString =
         "Server = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = SDB;";

            SqlConnection con = new SqlConnection(connectionString);
            con.Open();
            string queryFormat =
                "delete from Emp where No = {0}";

            string queryText = string.Format(queryFormat, no);


            SqlCommand cmd = new SqlCommand(queryText, con);

            int rowsAffected = cmd.ExecuteNonQuery();

            con.Close();
            return rowsAffected;
        }
    }

}
