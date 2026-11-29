#include<iostream>
using namespace std;

//destructor
// Note:- when we allocate memory for obj of class dynamically then it is job programmer to deallocated the 
//memeory using delete operator in c++ here destructor will be called.

class Point
{
    //default access specifier is private
    int x; //data member
    int y;//data member
    public :

        //Parameterless constructor or zero parameter constructor of class
        Point()
        {
            //initialize the data members of class
            x=10;
            y=20;
            cout<<"In side the Parameterless constructor of Point class...!"<<endl;
        }
        //parameterized constructor
        Point( int n1, int n2 )
        {
            //initialize the data members of class
            x=n1; //30
            y=n2;// 40
            cout<<"In side the Parameterized constructor of Point class...!"<<endl;
        }
        //member function
        //Facilitator (providing the service to accept the value of obj)
        void accept()
        {
            cout<<"Enter the value for x=";
            cin>>x;
            
            cout<<"Enter the value for y=";
            cin>>y;
        }
        //member function
        //Facilitator (providing the service to display the value of obj)
        void display()
        {
            cout<<"x="<<x<<endl;
            cout<<"y="<<y<<endl;
        }
        //destructor of class
        ~Point()
        {
            cout<<"Inside the destructor of class"<<endl; 
        }
};


int main()
{
    Point p1; // parameterless construtor will be  caaled //obj 
    //Note:- here construictor of point calss will be called to init an obj of class
    p1.display();

    Point p2(30,40);//parameterized constructor will be called//( init p2.x=30 and p2.y=40)
    p2.display();
    //Note:- destructor of a class will be called only once in a life span of object at last(when
    //object goes out of scope)
}