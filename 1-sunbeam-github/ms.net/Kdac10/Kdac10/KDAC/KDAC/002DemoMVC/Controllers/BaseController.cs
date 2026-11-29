using _002DemoMVC.Filters;
using Microsoft.AspNetCore.Mvc;

namespace _002DemoMVC.Controllers
{
    [LogFilter]
    public class BaseController : Controller
    {
    }
}
