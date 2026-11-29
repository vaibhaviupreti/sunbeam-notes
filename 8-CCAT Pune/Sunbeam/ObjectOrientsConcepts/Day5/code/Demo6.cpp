#include<iostream>
using namespace std;
//Deep copy

//use defined type
class Point
{
    //default access specifier is private
    int x; //data member
    int * y;//data member => pointer
    public :

        //Parameterless constructor or zero parameter constructor of class
        Point()
        {
            //initialize the data members of class
            x=10;
            y=new int(20); // dynamic mem allocation -> heap section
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
            this->y=new int(y);// // dynamic mem allocation -> heap section
            // // data_member = parameter
            // cout<<"Point(x,y) this="<<this<<endl;//address of calling object

          //  cout<<"In side the Parameterized constructor of Point class...!"<<endl;
        }

       //copy constructor
       Point(Point & p1)
       {
            //copy logic
            this->x=p1.x;
            this->y= new int(*p1.y); //seperatie mem
            cout<<"Copy con of Point class"<<endl;
       }

        //member function
        //Facilitator (providing the service to accept the value of obj)
        void accept()
        {
            cout<<"Enter the value for x=";
            cin>>x;
            
            cout<<"Enter the value for y=";
            cin>>*y;
        }
        //member function
        //Facilitator (providing the service to display the value of obj)
        void display()
        {
            cout<<"x="<<x<<endl;
            cout<<"y="<<*y<<endl;
        }

        void setY(int y)
        {
            *this->y=y;//modifying the value at  y

        }
        //destructor of class
        // ~Point()
        // {
        //     cout<<"Inside the destructor of class"<<endl; 
        // }
};


int main()
{
    Point p1(11,22); //existing obj
    Point p2=p1; //default copy constructor will be called
    p2.setY(30);//modifying the value at  y of p2
    p1.display();

}