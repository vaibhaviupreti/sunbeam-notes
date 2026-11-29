using _002DemoMVC.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.Mvc.Filters;
using Microsoft.AspNetCore.Mvc.ModelBinding;
using Microsoft.EntityFrameworkCore;
using _002DemoMVC.Filters;
namespace _002DemoMVC.Controllers
{

    
    public class HomeController : BaseController
    {
        KDACDBContext dbObject = null;
        public HomeController()
        {
            dbObject = new KDACDBContext();
        }


        public IActionResult Index()
        {
            return View(dbObject.Emps.ToList());
        }


        public IActionResult Create()
        {
            return View();
        }

        public IActionResult AfterCreate(Emp empCreated)
        {
             dbObject.Emps.Add(empCreated);
             dbObject.SaveChanges();
             return Redirect("/Home/Index");
        }

        public IActionResult Edit(int id)
        {
            try
            {
                Emp empSearched = dbObject.Emps.Find(id);
                if (empSearched!=null)
                {
                    return View(empSearched);
                }
                else
                {
                    throw new Exception("Kuch nai mila!");
                }
             
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

        public IActionResult Update(Emp udpatedEmp)
        {
            try
            {
                Emp empToBeUpdated = dbObject.Emps.Find(udpatedEmp.No);
                empToBeUpdated.Name = udpatedEmp.Name;
                empToBeUpdated.Address = udpatedEmp.Address;
                dbObject.SaveChanges();
                return Redirect("/Home/Index");

            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

        public IActionResult Delete(int id)
        {
            try
            {
                Emp empToBeDeleted = dbObject.Emps.Find(id);
                dbObject.Emps.Remove(empToBeDeleted);
                dbObject.SaveChanges();
                return Redirect("/Home/Index");
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }
    }

}
