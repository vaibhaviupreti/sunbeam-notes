using System.Diagnostics;
using Microsoft.AspNetCore.Mvc;
using webapp.Models;

namespace webapp.Controllers
{
    public class HomeController : Controller
   
    {
        CompanyDbContext dbObject = null;
        public HomeController()
        {
            dbObject = new CompanyDbContext();
        }

        public IActionResult Index()
        {
            return View(dbObject.Courses.ToList());
        }

        public IActionResult Create()
        {
            return View();
        }

        public IActionResult AfterCreate(Course empCreated)
        {
            dbObject.Courses.Add(empCreated);
            dbObject.SaveChanges();
            return Redirect("/Home/Index");
        }

        public IActionResult Edit(int id)
        {
            try
            {
                Course empSearched = dbObject.Courses.Find(id);
                return View(empSearched);
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

        public IActionResult Update(Course udpatedEmp)
        {
            try
            {
                Course empToBeUpdated = dbObject.Courses.Find(udpatedEmp.id);
                empToBeUpdated.Name = udpatedEmp.Name;
                empToBeUpdated.Type= udpatedEmp.Type;
                dbObject.SaveChanges();
                return Redirect("/Home/Index");

            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

        //public IActionResult Delete(int id)
        //{
        //    try
        //    {
        //        Emp empToBeDeleted = dbObject.Emps.Find(id);
        //        dbObject.Emps.Remove(empToBeDeleted);
        //        dbObject.SaveChanges();
        //        return Redirect("/Home/Index");
        //    }
        //    catch (Exception ex)
        //    {
        //        return View("Error", ex);
        //    }
        //}
    }

}
