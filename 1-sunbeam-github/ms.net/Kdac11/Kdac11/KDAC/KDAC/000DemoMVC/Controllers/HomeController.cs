using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.Mvc.Controllers;
using _000DemoMVC.Models;
using Microsoft.AspNetCore.Mvc.ViewEngines;
using Microsoft.AspNetCore.Mvc.Filters;
using Microsoft.Data.SqlClient;


namespace _000DemoMVC.Controllers
{
    public class HomeController : Controller
    {
        SDBContext dbObject = null;
        public HomeController()
        {
            dbObject = new SDBContext();
        }

        public override void OnActionExecuting(ActionExecutingContext context)
        {
            base.OnActionExecuting(context);
        }

        public override void OnActionExecuted(ActionExecutedContext context)
        {
            base.OnActionExecuted(context);
        }

        public IActionResult Index(string name)
        {
            #region Old Code 
            //List<Emp> emps = new List<Emp>() { 
            //    new Emp(){ No = 11, Name = "Chetan", Address = "Pune"},
            //    new Emp(){ No = 12, Name = "Ketan", Address = "Panji"},
            //    new Emp(){ No = 13, Name = "Manoj", Address = "Mumbai"}
            //};
            //return View("xyz", emp)
            #endregion

            List<Emp> emps = dbObject.GetEmps();
            return View(emps);
        }

        public IActionResult Create()
        {
            return View ();
        }

        public IActionResult AfterCreate(Emp empCreated)
        {
            int rowsAffected = dbObject.AddEmp(empCreated);
            if (rowsAffected > 0)
            {
                return Redirect("/Home/Index");
            }
            else
            {
                throw new Exception("We could not create new record!. Try again!");
            }
        }

        public IActionResult Edit(int id)
        {
            try
            {
                //throw new Exception("My Exception");
                Emp empSearched = dbObject.GetEmp(id);
                return View(empSearched);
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
                int rowsAffected = dbObject.UpdateEmp(udpatedEmp);
                if (rowsAffected > 0)
                {
                    return Redirect("/Home/Index");
                }
                else
                {
                    throw new Exception("We could not update your record!. Try again!");
                }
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
                int rowsAffected = dbObject.RemoveEmp(id);
                if (rowsAffected > 0)
                {
                    return Redirect("/Home/Index");
                }
                else
                {
                    throw new Exception("Something went wrong! try again");
                }
            }
            catch (Exception ex) 
            {
                return View("Error", ex);
            }
        }
    }


}
