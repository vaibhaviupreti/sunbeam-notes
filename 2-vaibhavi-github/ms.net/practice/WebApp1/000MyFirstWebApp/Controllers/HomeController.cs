using Microsoft.AspNetCore.Mvc;

namespace _000MyFirstWebApp.Controllers
{
    public class HomeController : Controller
    {
        public IActionResult Index()
        {
            return View();
        }
    }
}
