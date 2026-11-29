using WebAppMvc.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.Mvc.Filters;
using Microsoft.AspNetCore.Mvc.ModelBinding;
using Microsoft.EntityFrameworkCore;
using System.Diagnostics;


namespace WebAppMvc.Controllers
{
    public class HomeController : Controller
    {
        MovieTicketDBContext dbObject = null;
        public HomeController()
        {
            dbObject = new MovieTicketDBContext();
        }

        public IActionResult Index()
        {
            return View(dbObject.movies.ToList());
        }

        //Shows for a movie : added after lab exam
        public IActionResult ShowsForMovie(int id)
        {
            var movie = dbObject.movies.FirstOrDefault(m => m.MovieID == id);

            if (movie == null)
                return NotFound();

            var shows = dbObject.shows.Where(s => s.MovieID == id).ToList();

            ViewBag.Movie = movie;
            return View(shows);
        }

        public IActionResult Create()
        {
            return View();
        }

        public IActionResult AfterCreate(Movie movieCreated)
        {
            dbObject.movies.Add(movieCreated);
            dbObject.SaveChanges();
            return Redirect("/Home/Index");
        }

        public IActionResult Edit(int id)
        {
            try
            {
                Movie data = dbObject.movies.Find(id);
                return View(data);
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

//search movies by genre: Added after the exam
        public IActionResult SearchByGenre(string genre)
        {
            var result = dbObject.movies
            .Where(x => x.Genre.Contains(genre))
            .ToList();
            return View("Index",result);
        }

        public IActionResult Show(int id)
        {
            try
            {
                Movie data = dbObject.movies.Find(id);
                return View(data);
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

        public IActionResult DeleteConfirmation(int id)
        {
            try
            {
                Movie data = dbObject.movies.Find(id);
                return View(data);
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

        public IActionResult Update(Movie movieData)
        {
            try
            {
                Movie movieUpdat = dbObject.movies.Find(movieData.MovieID);
                movieUpdat.Title = movieData.Title;
                movieUpdat.Genre = movieData.Genre;
                dbObject.SaveChanges();
                return Redirect("/Home/Index");

            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }

        public IActionResult Delete(int id)
        {
            try
            {
                Movie delMovie = dbObject.movies.Find(id);
                dbObject.movies.Remove(delMovie);
                dbObject.SaveChanges();
                return Redirect("/Home/Index");
            }
            catch (Exception ex)
            {
                return View("Error", ex);
            }
        }
    }

    public class MyModelBinder : IModelBinder
    {
        public Task BindModelAsync(ModelBindingContext bindingContext)
        {
            throw new NotImplementedException();
        }
    }

}