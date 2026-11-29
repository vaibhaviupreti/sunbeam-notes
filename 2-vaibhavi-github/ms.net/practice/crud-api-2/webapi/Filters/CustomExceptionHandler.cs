using Microsoft.AspNetCore.Diagnostics;
using LoggersLib;
using System.Text.Json;
namespace webapi.Filters
{
    public class CustomExceptionHandler: IExceptionHandler
    {
        public ValueTask<bool> TryHandleAsync(HttpContext httpContext, Exception exception, CancellationToken cancellationToken)
        {
            FileLogger.CurrentLogger.Log(exception.Message);
            httpContext.Response.Redirect("/Error/Handle");
            return ValueTask.FromResult(true);

            // 2. Prepare the API-friendly response
            //var response = new
            //{
            //    Title = "An error occurred!",
            //    Status = StatusCodes.Status500InternalServerError,
            //    Detail = exception.Message,
            //    Instance = httpContext.Request.Path
            //};

            //// 3. Write a JSON response instead of redirecting
            //httpContext.Response.ContentType = "application/json";
            //httpContext.Response.StatusCode = StatusCodes.Status500InternalServerError;
            //await httpContext.Response.WriteAsync(JsonSerializer.Serialize(response), cancellationToken);

            //// Return true to indicate that the exception has been handled and shouldn't propagate further
            //return true;
        }
    }
}
