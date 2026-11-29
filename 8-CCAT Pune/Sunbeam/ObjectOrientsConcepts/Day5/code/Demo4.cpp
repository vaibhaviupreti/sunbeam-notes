#include<iostream>
using namespace std;
//copy constructor

//use defined type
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
          //  cout<<"In side the Parameterless constructor of Point class...!"<<endl;
        }

        //Note:-If name of data member and parameter passed to the member function is same then
        // it becomes mandatory to use this pointer inside that function to differentiate between 
        //the data member and local parameter to the function.

        //parameterized constructor
        Point( int x, int y )//name of parameter and name of data member of class are same
        {
            Point temp;
           // this =&temp; //not ok as this pointer is constant(read only)
            //initialize the data members of class
            this->x=x; //30
            // data_member = parameter
            this->y=y;// 40
            // // data_member = parameter
            // cout<<"Point(x,y) this="<<this<<endl;//address of calling object

          //  cout<<"In side the Parameterized constructor of Point class...!"<<endl;
        }

        //copy constructor
        Point(Point & p1) // p1 reference
        {
            //this=> holding an address of p2
            //copy logic => coping the state of p1 as it is into p2
            this->x=p1.x; //p2.x=p1.x
            this->y=p1.y; //p2.y =p1.y
            cout<<"Inside the copy constructor  of Point class"<<endl;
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
        // ~Point()
        // {
        //     cout<<"Inside the destructor of class"<<endl; 
        // }
};


int main()
{
    Point p1(11,22); //existing obj or old obj
   
    // Q. Create the exact copy of obj p1 as p2
    Point p2=p1;//p2.Point(p1);//here this pointer will hold an address of p2 and reference of p1 will
    //be passed to the copy constructor.
    
    //to init p2 copy constructor will get called // If we initialize object from existing object. 
    //Note:- when programmer does not write the copy constructor then compiler would provide the default
    //copy constructor.


    p2.display(); //x=11 , y=22

}