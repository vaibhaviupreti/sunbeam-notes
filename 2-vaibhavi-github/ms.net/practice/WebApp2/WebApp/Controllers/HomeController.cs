//using System.Diagnostics;
using Microsoft.AspNetCore.Mvc;
//using WebApp.Models;
using Microsoft.Data.SqlClient;
using WebApp.Models;
namespace WebApp.Controllers;

public class HomeController : Controller
{
    public IActionResult Employee()
    {
        string connectionString= "Data Source = (LocalDB)\\MSSQLLocalDB;Integrated Security = true;database = sunbeamdb;";
        //string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB;Integrated Security=True;Connect Timeout=30;Encrypt=False;Trust Server Certificate=False;Application Intent=ReadWrite;Multi Subnet Failover=False;database=sunbeamdb;";
        SqlConnection con = new SqlConnection(connectionString);
        con.Open();
        SqlCommand cmd = new SqlCommand("SELECT * FROM Employees", con);
        SqlDataReader reader = cmd.ExecuteReader();
        List<Employee> employees = new List<Employee>();
        while (reader.Read())
        {
            Employee emp = new Employee();
            emp.Id = Convert.ToInt32(reader["Id"]);
            emp.Name = reader["Name"].ToString();
            //emp.Dept = reader["Dept"].ToString();
            //emp.Salary = reader["Salary"].ToString();
            //emp.Address = reader["Address"].ToString();
            employees.Add(emp);
        }

        con.Close();
        return View(employees);
    }

  
}
