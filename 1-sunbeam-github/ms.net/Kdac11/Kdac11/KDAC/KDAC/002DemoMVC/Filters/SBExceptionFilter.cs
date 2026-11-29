using LoggersLib;
using Microsoft.AspNetCore.Diagnostics;

namespace _002DemoMVC.Filters
{
    public class SBExceptionFilter : IExceptionHandler
    {
        public ValueTask<bool> TryHandleAsync(HttpContext httpContext, Exception exception, CancellationToken cancellationToken)
        {
            FileLogger.CurrentLogger.Log(exception.Message);
            httpContext.Response.Redirect("/Error/Handle");
            return ValueTask.FromResult(true);
        }
    }
}
