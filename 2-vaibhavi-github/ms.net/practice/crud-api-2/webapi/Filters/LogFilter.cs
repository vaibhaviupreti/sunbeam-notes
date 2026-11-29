using LoggersLib;
using Microsoft.AspNetCore.Mvc.Filters;
namespace webapi.Filters
{
        public class LogFilter : ActionFilterAttribute
        {
            public override void OnActionExecuting(ActionExecutingContext context)
            {
                FileLogger.CurrentLogger.Log(context.HttpContext.Request.Path.Value + " is about to execute");
            }

            public override void OnActionExecuted(ActionExecutedContext context)
            {
                FileLogger.CurrentLogger.Log(context.HttpContext.Request.Path.Value + " executed!");
            }

            public override void OnResultExecuting(ResultExecutingContext context)
            {
                FileLogger.CurrentLogger.Log("Result / UI is about to be processed!");
            }

            public override void OnResultExecuted(ResultExecutedContext context)
            {
                FileLogger.CurrentLogger.Log("Result / UI processed!");
            }

        }
        //public class LogFilter : Attribute, IActionFilter, IResultFilter
        //{
        //    public void OnActionExecuted(ActionExecutedContext context)
        //    {
        //        throw new NotImplementedException();
        //    }

        //    public void OnActionExecuting(ActionExecutingContext context)
        //    {
        //        throw new NotImplementedException();
        //    }

        //    public void OnResultExecuted(ResultExecutedContext context)
        //    {
        //        throw new NotImplementedException();
        //    }

        //    public void OnResultExecuting(ResultExecutingContext context)
        //    {
        //        throw new NotImplementedException();
        //    }
        //}
    }
