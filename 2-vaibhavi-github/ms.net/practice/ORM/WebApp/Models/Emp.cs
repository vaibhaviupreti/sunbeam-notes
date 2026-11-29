using Microsoft.EntityFrameworkCore;
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace WebApp.Models
{

    public class KDACDBContext : DbContext
    {
        public DbSet<Emp> Emps { get; set; }
        public DbSet<Trainer> Trainers { get; set; }
        public DbSet<Subject> Subjects { get; set; }
        public DbSet<Hobby> Hobbies { get; set; }

        protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            optionsBuilder.UseSqlServer("Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=KDACDB;Integrated Security=True;Connect Timeout=30;Encrypt=False;Trust Server Certificate=False;Application Intent=ReadWrite;Multi Subnet Failover=False");
        }
    }

    [Table("Emp")]
    public class Emp
    {
        [Column("No", TypeName = "int")]
        [Key]
        public int No { get; set; }

        [Column("Name", TypeName = "varchar")]
        [StringLength(50)]
        public string Name { get; set; }

        [Column("Address", TypeName = "varchar")]
        [StringLength(50)]
        public string Address { get; set; }
    }

    [Table("Trainer")]
    public class Trainer
    {
        [Column("TrainerID", TypeName = "int")]
        [Key]
        public int TrainerID { get; set; }

        [Column("Name", TypeName = "varchar")]
        [StringLength(50)]
        public string Name { get; set; }

        public List<Subject> Subjects { get; set; }


    }

    [Table("Subject")]
    public class Subject
    {
        [Column("SubjectID", TypeName = "int")]
        [Key]
        public int SubjectID { get; set; }

        [Column("Title", TypeName = "varchar")]
        [StringLength(50)]
        public string Title { get; set; }

        public List<Trainer> Trainers { get; set; }
    }

}