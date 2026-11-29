using System.ComponentModel.DataAnnotations;

namespace webapp.Models
{
   
    public class Employee
    {
        [Key]
        public int EName { get; set; }
        public string Course{ get; set; }
        public string Dept { get; set; }
    }
}
