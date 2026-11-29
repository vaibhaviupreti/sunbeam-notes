using _002DemoMVC.Filters;
using Microsoft.AspNetCore.Mvc;

namespace _002DemoMVC.Controllers
{
    public class DemoController : BaseController
    {
        public IActionResult Index()
        {
            return View();
        }
    }
}
