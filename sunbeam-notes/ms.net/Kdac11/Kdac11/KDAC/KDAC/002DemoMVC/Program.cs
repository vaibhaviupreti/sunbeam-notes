using _002DemoMVC.Filters;
using _002DemoMVC.Helpers;

namespace _002DemoMVC
{
    public class Program
    {
        public static void Main(string[] args)
        {
            var builder = WebApplication.CreateBuilder(args);

            builder.Services.AddControllersWithViews();
            builder.Services.AddSession();
            builder.Services.AddCors((options) => 
            {
                options.AddPolicy("policy1", policy => { 
                    policy.WithOrigins("*").WithMethods("*").WithHeaders("*");
                });
                options.AddPolicy("policy2", policy => {
                    policy.WithOrigins("abc.com").WithMethods("GET").WithHeaders("*");
                });
                options.AddPolicy("policy2", policy => {
                    policy.WithOrigins("xyz.com").WithMethods("GET, POST").WithHeaders("*");
                });
            });


            //builder.Services.AddSingleton(typeof(ISpellChecker),
                                       //typeof(EnglishSpellChecker));

            //builder.Services.AddTransient(typeof(ISpellChecker),
            //                           typeof(EnglishSpellChecker));

            //builder.Services.AddScoped(typeof(ISpellChecker),
            //                           typeof(EnglishSpellChecker));

            //builder.Services.AddScoped(typeof(ISpellChecker),
            //                           typeof(HindiSpellChecker));

            //builder.Services.AddExceptionHandler<SBExceptionFilter>();

            var app = builder.Build();
            app.UseStaticFiles();
            //app.UseExceptionHandler("/Error/Handle");
          
            app.UseSession();

            app.UseRouting();
            app.UseCors();
            app.MapControllerRoute(
                name: "default",
                pattern: "{controller=Home}/{action=Index}/{id?}");

            app.Run();

        }
    }
}
