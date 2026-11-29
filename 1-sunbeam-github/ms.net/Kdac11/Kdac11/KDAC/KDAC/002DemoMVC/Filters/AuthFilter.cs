using Microsoft.AspNetCore.Mvc.Filters;

namespace _002DemoMVC.Filters
{
    public class AuthFilter : ActionFilterAttribute
    {
        public override void OnActionExecuting(ActionExecutingContext context)
        {
           string isUserLoggedIn  = context.HttpContext.Session.GetString("isUserLoggedIn");

            if (isUserLoggedIn == null || isUserLoggedIn != "true")
            {
                context.HttpContext.Response.Redirect("/Login/SignIn");
            }
        }
    }
}
