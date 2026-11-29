using Microsoft.AspNetCore.Mvc;
using System.Diagnostics;
using WebMVC.Models;
using System.Data.SqlClient;
using Microsoft.Data.SqlClient;
namespace WebMVC.Controllers
{
    public class HomeController : Controller
    {
        SunbeamdbContext dbObject = null;

        public HomeController()
        {
            dbObject = new SunbeamdbContext();
        }

        public IActionResult Index()
        {
            //db code removed
            List <Emp> emps = dbObject.GetEmps();
            return View(emps);
        }

        public IActionResult CreateUi()
        {
            return View("Create");
        }

        public IActionResult Edit(int id)
        {
            try
            {
                Emp empData = dbObject.GetEmp(id);
                return View(empData);
            }
            catch (Exception ex)
            {
                //throw ex;
                return View("Error", ex);
            }
        }

        public IActionResult Update(Emp data)
        {
            try
            {
                int rowsAffected = dbObject.UpdateEmp(data);
                if (rowsAffected > 0)
                {
                    return Redirect("/Home/Index");
                }
                else
                {
                    throw new Exception("Update Failed. Please try later");
                }

            }
            catch (Exception ex)
            {
                //throw ex;
                return View("Error", ex);
            }
        }

        public IActionResult Create(Emp data)
        {
            try
            {
                int count = dbObject.CreateEmp(data);
                if (count > 0)
                {
                    return Redirect("/Home/Index");
                    //return View("Index");
                }
                else
                {
                    throw new Exception("Create Failed.");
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
                int rowsAffected = dbObject.DeleteEmp(id);
                if (rowsAffected > 0)
                {
                    return Redirect("/Home/Index");
                }
                else
                {
                    throw new Exception("Delete Failed.");
                }

            }
            catch (Exception ex)
            {
                //throw ex;
                return View("Error", ex);
            }
        }



    }
}
