using _002DemoMVC.Models;
using Microsoft.AspNetCore.Cors;
using Microsoft.AspNetCore.Mvc;

namespace _002DemoMVC.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    [EnableCors(PolicyName ="policy1")]
    public class EmpsController : ControllerBase
    {
        KDACDBContext dbObject = new KDACDBContext();
        [HttpGet]
        public IEnumerable<Emp> Get()
        {
            return dbObject.Emps.ToList();
        }

        [HttpGet("{id}")]
        public Emp Get(int id)
        {
            return dbObject.Emps.Find(id);
        }

        // POST api/<EmpsController>
        [HttpPost]
        public void Post([FromBody] Emp emp)
        {
            dbObject.Emps.Add(emp);
            dbObject.SaveChanges();
        }

        [HttpPut("{id}")]
        public void Put(int id, [FromBody] Emp updatedEmp)
        {
            Emp emp = dbObject.Emps.Find(id);
            emp.Name = updatedEmp.Name;
            emp.Address = updatedEmp.Address;
            dbObject.SaveChanges();
        }


        [HttpDelete("{id}")]
        public void Delete(int id)
        {
            Emp emp = dbObject.Emps.Find(id);
            dbObject.Emps.Remove(emp);
            dbObject.SaveChanges();
        }
    }
}
