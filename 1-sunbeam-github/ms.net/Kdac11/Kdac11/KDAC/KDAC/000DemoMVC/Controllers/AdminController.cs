using Microsoft.AspNetCore.Mvc;

namespace _000DemoMVC.Controllers
{
    public class AdminController : Controller
    {
        public AdminController()
        {
            
        }
        public IActionResult Show()
        {
            try
            {
                return View("Show");
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }
    }
}
