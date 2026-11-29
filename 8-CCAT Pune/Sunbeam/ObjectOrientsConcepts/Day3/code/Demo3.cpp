#include<iostream>
using namespace std;
//inspector or getter function:- 
//mutator or setter function
class Point
{
    //default access specifier is private
    private:
        int x; //data member
        int y;//data member
    public :

        //inspector or getter
        int getX()
        {
            return x; // returning the value of private data memeber out side the class
        }
        int getY()
        {
            return y; // returning the value of private data memeber out side the class
        }

        //mutator or setter function
        void setX(int n1) //100
        {
            x=n1; //100 //changing the value of private data member
        }
         //mutator or setter function
         void setY(int n2)//200
         {
            y=n2; //200//changing the value of private data member
         }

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
       
};


int main()
{
    Point p1; // parameterless construtor will be  caaled //obj 
    //Note:- here construictor of point calss will be called to init an obj of class
    
    //access the value of private data members out side the class
//    cout<<"p1.x="<<p1.getX()<<endl;//10//calling the getter function //p1.x;
        
   cout<<"p1.y="<<p1.getY()<<endl;//20//calling the getter function //p1.y;
    //change or mutate the value of private data member(x and y) out side the class
    p1.setX(100);  // p1.x=100;
    p1.setY(200); // p1.y=200;
    cout<<"Values of x and y after changing "<<endl;
      //access the value of private data members out side the class
   cout<<"p1.x="<<p1.getX()<<endl;//10//calling the getter function //p1.x;
        
   cout<<"p1.y="<<p1.getY()<<endl;//20//calling the getter function //p1.y;

}