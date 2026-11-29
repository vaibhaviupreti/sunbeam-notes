#include<iostream>
using namespace std;

//operator overloading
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
        
        //1. operator overloading as member function
        Point operator+(Point & p2)
        {
            // Some other meaning(overload the + operator)
            // Point p3 =p1+p2 ;  
            // p3.x=p1.x+p2.x;
            // p3.y=p1.y+p2.y;
            Point temp; //temp var to store the result
                  // 10   + 10 =>20
            temp.x=this->x+p2.x;
                   //20 + 20 =>40 
            temp.y=this->y+p2.y;

            return temp; //returning the result 
        }
        void display()
        {
            cout<<"x="<<x<<endl;
            cout<<"y="<<y<<endl;
        }
        friend Point operator-(Point & p1, Point & p2);//declariong operator-() function as friend function to the class point
        ~Point()
        {
            cout<<"Inside the destructor of class"<<endl; 
        }
};


// 2. operator overloading using non member function
Point operator-(Point& p1, Point &p2)
{
    // Some other meaning(overload the + operator)
    // Point p3 =p1+p2
    // p3.x=p1.x+p2.x;
    // p3.y=p1.y+p2.y;
    // to do this we need overload the + operator
    Point temp;//temp var to store the result
          // 10-10 =>0 
    temp.x=p1.x-p2.x;
            //20 - 20 => 0
    temp.y=p1.y-p2.y;
    return temp;
}


int main()
{
   // int r=10+20; // + is operator having 2 operands 10 and 20 ( of type int => premetive data type)
  //  cout<<"r="<<r<<endl;//30
    Point p1 , p2;//p1 and p2 used defined type
    Point p3 =p1+p2;// p1.operator+(p2);// here p1 address will be passed as this pointer and p2 will
    //be passed as parameter or argument.
    //Problem=> + is operator having 2 operands p1 and p1 ( of type class Point => usedifined data type)
    //+ operator does not have any idea how to add p1 and p2
    //Solution=> In this case we need to make + operator understand "some other meaning" (operatotr overloading)
    //to add 2 user defined class objects(here Point class object).
    /*
        Some other meaning(overload the + operator)
        Point p3 =p1+p2
        p3.x=p1.x+p2.x;
        p3.y=p1.y+p2.y;
        to do this we need overload the + operator

    */
   // p3.display();//p3 is holding an addition of p1 and p2 we are displaying it here
    
    p3=p1-p2;  // operator-(p1,p2);// here operator - is overloaded as non member function so p1 and p2 will be 
    //passed to the operator- non member function as parameter / argument.
    /*
        some other meaning
        temp.x= p1.x-p2.x;
        temp.y=p1.y-p2.y;
         to do this we need overload the - operator
    */
    
    //Problem=>- is operator having 2 operands p1 and p2 ( of type class Point => usedifined data type)
    //- operator does not have any idea how to add p1 and p2
    //Solution=> In this case we need to make - operator understand "some other meaning" (operatotr overloading)
    //to sub 2 user defined class objects(here Point class object).
    p3.display();
}