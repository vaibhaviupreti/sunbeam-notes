using Microsoft.EntityFrameworkCore;
using System.ComponentModel.DataAnnotations;

namespace webapp.Models
{
    public class CompanyDbContext : DbContext
    {
        public DbSet <Course> Courses { get; set; }
        //public DbSet <Employee> Employees { get; set; }

        protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            optionsBuilder.UseSqlServer("Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=Company;Integrated Security=True;Connect Timeout=30;Encrypt=False;Trust Server Certificate=False;Application Intent=ReadWrite;Multi Subnet Failover=False");
        }
    }
    public class Course
    {
        [Key]
        public int id { get; set; }
        public string Name { get; set; }
        public string  Type { get; set; }
    }
}
