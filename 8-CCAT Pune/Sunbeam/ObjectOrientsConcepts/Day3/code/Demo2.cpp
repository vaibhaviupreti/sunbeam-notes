#include<iostream>
using namespace std;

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
        void accept()
        {
            cout<<"Enter the value for x=";
            cin>>x;
            
            cout<<"Enter the value for y=";
            cin>>y;
        }
        //member function
        void display()
        {
            cout<<"x="<<x<<endl;
            cout<<"y="<<y<<endl;
        }
};


int main()
{
    Point p1; // parameterless construtor will be  caaled //obj 
    //Note:- here construictor of point calss will be called to init an obj of class
    p1.display();

    Point p2(30,40);//parameterized constructor will be called//( init p2.x=30 and p2.y=40)
    p2.display();


}