using ProductLibrary;

namespace ProductApp
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Product1 product = new Product1(1, "Laptop", 50000);
            Console.WriteLine("Product Information:");
            product.DisplayInfo();

            Console.WriteLine();


            ElectronicsProduct electronicsProduct = new ElectronicsProduct(2, "Smartphone", 20000, "Samsung", 2);
            Console.WriteLine("Electronics Product Information:");
            electronicsProduct.DisplayInfo();
        }
    }
}


