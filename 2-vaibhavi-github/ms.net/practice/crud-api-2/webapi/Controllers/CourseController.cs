using Microsoft.AspNetCore.Mvc;
using webapi.Models;
using webapi.Filters;
// For more information on enabling Web API for empty projects, visit https://go.microsoft.com/fwlink/?LinkID=397860

namespace webapi.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    [LogFilter]
    public class CourseController : ControllerBase
    {
        CollegeDbContext dbObject = new CollegeDbContext();
        
        [HttpGet]
        public IEnumerable<Course> Get()
        {
            return dbObject.Courses.ToList();
        }

        [HttpGet("{id}")]
        public Course Get(int id)
        {
           return dbObject.Courses.Find(id); 
        }

        [HttpPost]
        public void Post([FromBody] Course course)
        {
            dbObject.Courses.Add(course);
            dbObject.SaveChanges();
        }

        [HttpPut("{id}")]
        public void Put(int id, [FromBody] Course value)
        {
            Course course = dbObject.Courses.Find(id);
            course.Title = value.Title;
            course.Fee = value.Fee;
          
        }

        [HttpDelete("{id}")]
        public void Delete(int id)
        {
            Course course = dbObject.Courses.Find(id);
            dbObject.Courses.Remove(course);
            dbObject.SaveChanges();
        }
    }
}
