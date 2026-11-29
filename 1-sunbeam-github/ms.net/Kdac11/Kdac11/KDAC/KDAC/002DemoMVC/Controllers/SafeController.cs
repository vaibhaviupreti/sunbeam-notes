using _002DemoMVC.Filters;
using Microsoft.AspNetCore.Mvc;

namespace _002DemoMVC.Controllers
{
    [AuthFilter]
    public class SafeController : Controller
    {
        public IActionResult Index()
        {
            return View();
        }
    }
}
