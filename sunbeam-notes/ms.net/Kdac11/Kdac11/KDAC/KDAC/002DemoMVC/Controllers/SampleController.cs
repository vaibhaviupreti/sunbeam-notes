using _002DemoMVC.Models;
using Microsoft.AspNetCore.Mvc;

namespace _002DemoMVC.Controllers
{
    public class SampleController : Controller
    {
        public IActionResult Index()
        {
            Emp emp = new Emp() { No = 1, Name = "mahesh", Address = "pune" };
            User user = new User() { Username = "abc" };
            string message = "This is my message";

            //ViewData["MyMessage"] = message;
            //ViewData["MyUser"] = user;

            ViewBag.MyMessage = message;
            ViewBag.MyUser = user;

            return View(emp);
        }

        [HttpPost]
        public IActionResult Index(IFormCollection collection)
        {
            //Get data from UI via collection obejct
            //use below code to get data from form
            //collection["MyMessage"]
            //collection["Username"]
            return null;
        }
    }
}
