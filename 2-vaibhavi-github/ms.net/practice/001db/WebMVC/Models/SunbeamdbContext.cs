using Microsoft.Data.SqlClient;

namespace WebMVC.Models
{
    public class SunbeamdbContext
    {
        public List<Emp> GetEmps()
        {
            #region Database Code
            string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB; Initial Catalog=sunbeamdb; Integrated Security=True";


            SqlConnection con = new SqlConnection(connectionString);
            con.Open();

            SqlCommand cmd = new SqlCommand("SELECT * FROM Emp", con);

            SqlDataReader reader = cmd.ExecuteReader();

            List<Emp> emps = new List<Emp>();
            while (reader.Read())
            {
                Emp emp = new Emp();
                emp.Id = Convert.ToInt32(reader["Id"]);
                emp.Name = reader["Name"].ToString();
                emp.Address = reader["Address"].ToString();
                emps.Add(emp);
            }
            con.Close();
            return emps; //rather than view

            #endregion
        }
        public Emp GetEmp(int id)
        {
            List<Emp> data = GetEmps();
            Emp empData = (from emp in data
                           where emp.Id == id
                           select emp).First();
            return empData;
        }

        public int UpdateEmp(Emp updatedEmp)
        {
            string connectionString =
                     "Server = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = sunbeamdb;";

            SqlConnection con = new SqlConnection(connectionString);
            con.Open();

            //string queryText ="update Emp set Name = '" + updatedEmp.Name + "', Address = '"+ updatedEmp.Address  + "' where No = " + updatedEmp.Id;

            string queryFormat = "update Emp set Name = '{0}', Address = '{1}' where Id = {2}";

            string queryText = string.Format(queryFormat, updatedEmp.Name, updatedEmp.Address, updatedEmp.Id);
            SqlCommand cmd = new SqlCommand(queryText, con);
            int rowsAffected = cmd.ExecuteNonQuery();
            return rowsAffected;
        }
        public int DeleteEmp(int id)
        {
            string connectionString =
                     "Server = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = sunbeamdb;";
            SqlConnection con = new SqlConnection(connectionString);
            con.Open();
            string queryFormat = "delete from Emp where Id = {0}";
            string queryText = string.Format(queryFormat, id);
            SqlCommand cmd = new SqlCommand(queryText, con);
            int rowsAffected = cmd.ExecuteNonQuery();
            return rowsAffected;
        }

        public int CreateEmp(Emp newEmp)
        {
            string connectionString =
                     "Server = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = sunbeamdb;";
            SqlConnection con = new SqlConnection(connectionString);
            con.Open();
            string queryFormat = "insert into Emp (Name, Address) values ('{0}', '{1}')";
            string queryText = string.Format(queryFormat, newEmp.Name, newEmp.Address);
            SqlCommand cmd = new SqlCommand(queryText, con);
            int rowsAffected = cmd.ExecuteNonQuery();
            return rowsAffected;
        }
    }
}
