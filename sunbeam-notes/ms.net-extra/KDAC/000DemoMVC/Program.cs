namespace _000DemoMVC
{
    public class Program
    {
        public static void Main(string[] args)
        {
            var builder = WebApplication.CreateBuilder(args);
            builder.Services.AddControllersWithViews();
            var app = builder.Build();
            app.UseStaticFiles();
            app.UseCors();
            app.UseRouting();
            //app.MapControllerRoute(
            //    name: "myroute",
            //    pattern: "{controller=Home}/{action=Index}/{id?}/{name?}");

            app.MapControllerRoute(
                name: "default",
                pattern: "{controller=Home}/{action=Index}/{id?}");
            app.Run();
        }
    }
}
