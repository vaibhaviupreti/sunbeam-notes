#include<iostream>
using namespace std;

//Heap based object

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
    //statica memroy
    Point p1; //p1 obj of class Point stoder in stack section memory will be allocated
    //by compiler hence compiler will deallocate the memory of p1 obj

    //dynamic memory allocation for class obj
    // Heap based object
    Point * ptr=new Point;//new will allocagte the dynamic memory in heap section 
    //and to initialise an obj it will call the constructor of class and after init
    //the address of dynamic memory will be returned.
    ptr->display();
    delete ptr; //deallocated dynamic memory
    ptr=NULL; //to avoids the dangling pointer

}