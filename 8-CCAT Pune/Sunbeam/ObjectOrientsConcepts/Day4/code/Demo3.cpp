#include<iostream>
using namespace std;

class Point
{
    const int x;//constant data member
    int y; //non constant data member

    public:
        //Note:- to initialize the constant data member of you should initialize it in
        //constructor members initializers list
        Point(): x(10)
        {
            // x=10;//not ok as x is constant data member
            y=20; // ok as y is non constant data member
        }
        //non constant member function
        void print()
        {
            //++x; //not ok as x is constant
            cout<<"x="<<x<<endl; //10
            // cout<<"++y="<<++y<<endl; //20+1=>21
            display(); //calling constant member function inside the non constant member function
            //is allowed.
        }

        //constatn memeber function
        void display() const
        {
            // ++x; //not ok as x is constant
            cout<<"x="<<x<<endl;
            // ++y;//not ok
            //Note:- In constant member function non constant data members will act like a 
            //constant data memeber
            cout<<"y"<<y<<endl;
           //print();//not ok => you can not call the non constant member function 
           //inside the constant member function
            hi();//you can call  constant memebr function in another constant member function

        }

         //constant member function
         void hi() const
         {
            cout<<"Hi students"<<endl;
         }

};//end of class

int main()
{
    Point p1; //p1 is non constant obj of class
    const Point p2;//p2 is constant obj of class
    p1.print(); // calling non constant memebr function with non constant obj of class
    p1.display();// calling  constant memebr function with non constant obj of class

   //p2.print();//not ok// calling non constant memebr function with  constant obj of class is not allowed
    p2.display(); // calling  constant memebr function with  constant obj of class, it is  allowed
}