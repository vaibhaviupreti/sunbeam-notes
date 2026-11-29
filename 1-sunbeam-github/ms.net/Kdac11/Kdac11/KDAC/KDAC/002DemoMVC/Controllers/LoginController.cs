using _002DemoMVC.Filters;
using _002DemoMVC.Models;
using Microsoft.AspNetCore.Mvc;

namespace _002DemoMVC.Controllers
{
    public class LoginController : Controller
    {
        public IActionResult SignIn()
        {
            return View();
        }

        [HttpPost]
        public IActionResult SignIn(User user)
        {
            //Write code for user check w.r.t. database
            // - to be written by Sunbeam Karad Students
            if (user.Username == "mahesh" && user.Password == "123")
            {
                ControllerContext.HttpContext.Session.SetString("isUserLoggedIn", "true");
                return Redirect("/Home/Index");
            }
            else
            {
                ViewBag.ErrorMessage = "Check your credentials!";

                return View();
            }
        }

        public IActionResult Signout()
        {
            ControllerContext.HttpContext.Session.Remove("isUserLoggedIn");
            return Redirect("/Login/SignIn");
        }
    }
}
