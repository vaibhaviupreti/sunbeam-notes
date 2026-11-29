using ProductLibrary;

namespace ProductLibrary
{
    public class Product1
    {
        public int _productId { get; set; }
        public string _productName { get; set; }
        public decimal _price { get; set; }

        public Product1(int _productId,string _productName,decimal _price )
        {
            this._productId = _productId;
            this._productName = _productName;
            this._price = _price;

        }

        public virtual void DisplayInfo()
        {
            Console.WriteLine($"Product Id:{_productId}");
            Console.WriteLine($"Product Name: {_productName}");
            Console.WriteLine($"Product price:{_price}");
        }
    }
}
namespace ProductLibrary
{
    public class ElectronicsProduct : Product1
    {
        public string Brand { get; set; }
        public int WarrantyInYears { get; set; }

        public ElectronicsProduct(int productId, string productName, decimal price, string brand, int warrantyInYears): base(productId, productName, price)
        {
            Brand = brand;
            WarrantyInYears = warrantyInYears;
        }

        public override void DisplayInfo()
        {
            base.DisplayInfo();
            Console.WriteLine($"Brand: {Brand}");
            Console.WriteLine($"Warranty: {WarrantyInYears} years");
        }
    }
}


