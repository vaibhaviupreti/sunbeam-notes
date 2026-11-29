#include<iostream>
using namespace std;
//shape class is abstract class => class which is having at least 1 pure virtual function 
// called as abstract class
class Shape
{
    public:
    virtual void calArea()=0;//ok// pure virtual function
    // //virtual void calArea();//Not ok as pure virtual function
    // virtual void calArea()=0{};//Not ok as pure virtual function
    // non virtual function
    void hi()
    {
        cout<<"Hi You are Using Shape Abstract class Operations...!"<<endl;
    }
};


// //derived class
class Circle: public Shape
{
    private:
       double rad;
    public:
         Circle()
        {
            rad=15.23;
          
        }
       //overriding the pure virtual function
       void calArea()
       {
            cout<<"Area of a circle="<<3.142*rad*rad<<endl;
       }
 };

class Rectangle: public Shape
{
    double len;
    double bre;
    public:
    Rectangle()
    {
        len=12.32;
        bre=10.56;

    }
     //overriding the pure virtual function
    void calArea()
    {
        cout<<"Area of rectangle"<<len*bre<<endl;
    }

};


int main()
{
    //Shape sh1; // you xcxan not create an obj of abstract class
    //Note:- you can create poiner or reference of an abstract class
    //Q. Is it medetory to override the pure virtual function in derived class?
    // Ans => when you do not override the pure virtual function in derived class
    //your derived class will also become an abstrct class
     Circle c1;
    // c1.calArea();
    Shape *shptr;
    shptr=&c1;
    shptr->calArea();//circle class calArea() will be called
    Rectangle r1;
    shptr=&r1;
    shptr->calArea();
}