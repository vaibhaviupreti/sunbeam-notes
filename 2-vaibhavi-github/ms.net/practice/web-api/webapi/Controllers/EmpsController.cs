using Microsoft.AspNetCore.Mvc;
using webapi.Models;

// For more information on enabling Web API for empty projects, visit https://go.microsoft.com/fwlink/?LinkID=397860

namespace webapi.Controllers
{
    
    //APIDbContext dbObject = new KDACDBContext();

    [Route("api/[controller]")]
    [ApiController]
    public class EmpsController : ControllerBase
    {
        APIDbContext dbObject = new APIDbContext();
        // GET: api/<EmpsController>
        [HttpGet]
        public IEnumerable<Emp> Get()
        {
            return dbObject.Emps.ToList();
        }

        // GET api/<EmpsController>/5
        [HttpGet("{id}")]
        public Emp Get(int id)
        {
            return dbObject.Emps.Find(id);
        }

        // POST api/<EmpsController>
        [HttpPost]
        public void Post([FromBody] Emp value)
        {
            dbObject.Emps.Add(value);
            dbObject.SaveChanges(); 
        }

        // PUT api/<EmpsController>/5
        [HttpPut("{id}")]
        public void Put(int id, [FromBody] Emp updatedEmp)
        {
            Emp emp = dbObject.Emps.Find(id);
            emp.Name = updatedEmp.Name;
            emp.Address = updatedEmp.Address;
            dbObject.SaveChanges();

        }

        // DELETE api/<EmpsController>/5
        [HttpDelete("{id}")]
        public void Delete(int id)
        {
            Emp emp = dbObject.Emps.Find(id);
            dbObject.Emps.Remove(emp);
            dbObject.SaveChanges();
        }
    }
}
