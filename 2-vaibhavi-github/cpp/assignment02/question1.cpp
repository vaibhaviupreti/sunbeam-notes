// Q1. Write a menu driven program to calculate volume of the box(length * width * height).
// Provide parameterless, parameterized(with 3 parameters) and single
// paramaterized constructor.
// Create the local objects in respective case and call the function to caluclate area.
// Menu options
// -->
// 1. Calculate Volume with default values
// 2. Calculate Volume with length,breadth and height with same value
// 3. Calculate Volume
// with different length,breadth and height values.

// default contructor - if you have given params const

#include <iostream>
using namespace std;

class calculateVolume{
    // private:
    float length;
    float width;
    float height;

    public:
    // parameterless constructor
    calculateVolume(){
        cout<<"Non parameterized constructor"<<endl;
        length=1; width=1; this->height=1;
        }
    // single parameter constructor
    calculateVolume(float s){
        length=s; width=s; this->height=s;
    }
    // three parameter constructor
    calculateVolume(float l,float b,float h){
        length=l; width=b; height=h;
    }
    
    float calcVolume(){
        return length*width*height;
    }

    void printData(){
        cout<<"calculated volume: "<<calcVolume()<<endl;

    }

};

int main(){
    cout<<"Hello! calculate volume of the box.."<<endl;
    cout<<"1. Calculate Volume with default values"<<endl;
    cout<<"2. Calculate Volume with length,breadth and height with same value"<<endl;
    cout<<"3. Calculate Volume"<<endl;

   int val;
   cout<<"enter a choice: ";
   cin>>val;

    switch (val)
    {
    case 1:
        {
        calculateVolume v1;  
        v1.printData();            
        break;
        }
    case 2:
        {cout<<"enter a side.(Assuming l,b,h are same: )";
        float s;
        cin>>s;
        calculateVolume v1(s);   
        v1.printData();             
        break;}
    case 3:
        {float l,b,h;
        cout<<"enter l b h"<<endl;
        cin>>l>>b>>h;
        calculateVolume v1(l,b,h); 
        v1.printData();               
        break;}
    
    default:
        cout<<"default";
        break;
    }
}