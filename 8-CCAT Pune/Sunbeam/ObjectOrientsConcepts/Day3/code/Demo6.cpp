#include<iostream>
using namespace std;


//Constructor member init list
class Point
{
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
    p1.display();

    Point p2(30,40);//parameterized constructor will be called//( init p2.x=30 and p2.y=40)
    cout<<"in main() address of p2="<<&p2<<endl;
    p2.display();
}