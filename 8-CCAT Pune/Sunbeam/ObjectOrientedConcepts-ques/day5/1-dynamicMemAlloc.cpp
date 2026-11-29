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
        ~ Point(){
            cout<<"Inside Point's destructor"<<endl;
        }   
};

int main(){
    cout<<"hi"<<endl;
    Point p1;
    // it is not copying..... i wrote this earlier: copying obj p1 to p2 (default_CC->shallow_copy->compiler)
    Point p2=p1; //p2 is initialized with already existing object p1
    // if constructor is there it will get called otherwise compiler will provide constructor and by default it creates shallow copy
    // ambiguity : because we have pointer [int * y;] data member
    
    
    // early observations_______________________________
    //destructor got called 2 times, for p1 and p2 maybe
    // for p2 : no constructor was called  
    
}


// this code is copied later to explain shallow copy:shallow-copy.cpp