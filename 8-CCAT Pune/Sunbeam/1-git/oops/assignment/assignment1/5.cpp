//inline functiom
// 5> Write a inline function to calculate area of triangle.
// Input base and Height from user and print the result.

#include <iostream>
using namespace std;

inline double calcArea(int shape){
     double base=10, height=5;
    //  double area= 1/2*(base*height);
    //  double area= (base*height)*1/2;
    //  return area;
    switch(shape){
        case 1:
            cout<<"provide base and height for the area of triangle."<<endl;
            // cin>>base,height;
            double base=1, height=1;
            double area= (base*height)*1/2;
            cout<<"area of triangle with given base and height"<<area<<endl;
            break;
        
        default: 
            cout<<"Invalid input.. Please enter again";
            break;
    }
}

int main(){
    // cout<<"Area finder: select 1 for triangle";
    double result=calcArea(1);
    // cout<<"calculated area is "<<result<<" sq units."<<endl;

   
}