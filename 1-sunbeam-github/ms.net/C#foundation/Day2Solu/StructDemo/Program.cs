namespace StructDemo
{


    struct Point
    {
       private int _x;
       private  int _y;

        public Point()
        {
            this._x = 10;
            this._y = 20;
            
        }
        public Point(int x,int y)
        {
            this._x = x;
            this._y = y;

        }

        public void SetX(int x)
        {
            this._x = x;
        }
        public int  GetX()
        {
            return _x;
        }

        public int Y
        {
            set { this._y = value; }
            get { return _y; }
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            Point p1= new Point();

            Console.WriteLine(p1.GetX());
            p1.Y = 40;int result = p1.Y;
            int y = p1.Y = 80;
            Console.WriteLine(y);
            Console.WriteLine(p1.Y);


        }
    }
}
