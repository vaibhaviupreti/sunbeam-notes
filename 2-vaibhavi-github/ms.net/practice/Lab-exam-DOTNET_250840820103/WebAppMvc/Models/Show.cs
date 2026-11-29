using System.ComponentModel.DataAnnotations;

namespace WebAppMvc.Models
{
    
    public class Show
    {

        [Key]
        public int ShowID { get; set; }
        public string ShowTime { get; set; }
        public int MovieID { get; set; }
    }
}
