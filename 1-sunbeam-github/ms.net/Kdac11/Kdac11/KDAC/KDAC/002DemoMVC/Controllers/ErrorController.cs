using Microsoft.AspNetCore.Mvc;

namespace _002DemoMVC.Controllers
{
    public class ErrorController : Controller
    {
        public IActionResult Handle()
        {
            return View();
        }
    }
}
