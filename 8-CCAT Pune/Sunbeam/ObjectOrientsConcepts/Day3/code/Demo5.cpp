#include<iostream>
using namespace std;

//this pointer:- it is implicit constant pointer passed to the called non static function,
//holding an address of current calling object. 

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
            // data_member = parameter
            cout<<"Point(x,y) this="<<this<<endl;//address of calling object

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
    // Point p1; // parameterless construtor will be  caaled //obj 
    // //Note:- here construictor of point calss will be called to init an obj of class
    // p1.display();

    Point p2(30,40);//parameterized constructor will be called//( init p2.x=30 and p2.y=40)
    //Note:- here p2 object is resposible for calling the paramterized constructror of point class
    //hence p2 is calling object
    //It is implicit constant pointer available in side the each non static member function of a class,
    //holding an address of current calling object.
    cout<<"in main() address of p2="<<&p2<<endl;
    p2.display();
    //Note:- destructor of a class will be called only once in a life span of object at last(when
    //object goes out of scope)
}