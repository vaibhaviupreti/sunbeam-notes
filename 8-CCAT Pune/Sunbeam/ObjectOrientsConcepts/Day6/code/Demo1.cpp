#include<iostream>
using namespace std;
//friend function

//Constructor member init list
class Point
{
    private:
        int x; //data member
        int y;//data member
    public :

        //Parameterless constructor or zero parameter constructor of class
        Point():x(10) , y(20) //constructor members intializers list
        {  
            cout<<"In side the Parameterless constructor of Point class...!"<<endl;
        }

  
        //parameterized constructor
        Point( int x, int y ):x(x),y(y)//name of parameter and name of data member of class are same
        {
  
            cout<<"In side the Parameterized constructor of Point class...!"<<endl;
        }
        
        friend void display(Point p1); // declaring the global function display() as friend function
        ~Point()
        {
            cout<<"Inside the destructor of class"<<endl; 
        }
};

//non member function (global function) 
//friend function
void display(Point p1)
{
    cout<<"x="<<p1.x<<endl;//accessing the private data member of Point class out side the class
    cout<<"y="<<p1.y<<endl;//accessing the private data member of Point class out side the class
}

int main()
{
    Point p1; 
    display(p1);//calling friend function
    
}
 