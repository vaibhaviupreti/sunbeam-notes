// shallow copy

#include<iostream>
using namespace std;

class Point{
    // data members
    private:
        int x;
        int * y; 

    // constructor
    public:
        Point()
        {
            cout<<"Inside Point's constructor"<<endl;
        }

        // destructor
        // ~ Point(){
        //     cout<<"Inside Point's destructor"<<endl;
        // } 

        void display()
        {
            cout<<"x="<<x<<endl;
            cout<<"y="<<y<<endl;
        }  

        void setX(int x){
            this->x=x; //this? how is it passed?
        }

        void setY(int * y){
            this->y=y; //this? how is it passed?
        }
};

int main(){
    cout<<"hi"<<endl;
    Point p1;
    Point p2=p1; //init. p2 with existing obj. p1

    // calling display function for p1 and p2
    cout<<"old values.........................."<<endl;
    p1.display();
    p2.display();

    // setting data member x=10 in p2
    p2.setX(10);
    p2.setY(20);
    // setting data member y=20 in p2

    // calling display function for p1 and p2
    cout<<"new values.........................."<<endl;
    p1.display();
    p2.display();

}

