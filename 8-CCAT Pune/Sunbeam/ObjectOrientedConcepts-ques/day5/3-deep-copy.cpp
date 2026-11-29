// Shallow copy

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
        
};

int main(){
    cout<<"hi"<<endl;
    Point p1;
    Point p2=p1; //shallow copy //no CC written
    
}