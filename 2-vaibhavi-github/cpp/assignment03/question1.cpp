// Assignment 3
// Q1. Write a class to find volume of a Cylinder by using following members. (volume of
// Cylinder=3.14 * radius * radius *height) ( use static wherever needed. hint PI)

// Class having following member functions:
// Cylinder()
// Cylinder(double radius, double height)
// getRadius()
// setRadius()
// getHeight()
// setHeight()
// calculateVolume()
// Initialize members using constructor member initializer list.

#include<iostream>
using namespace std;

class Cylinder{
    private:
    double radius;
    double height;
    static double PI;

    public:
    Cylinder():radius(0),height(0){
        cout<<"constructor"<<endl;
    }

    Cylinder(double radius, double height){
        cout<<"parametrr.. constructor"<<endl;
        this->radius=radius;
        this->height=height;
    }

    void getRadius(){
        cout<<"Radius= "<<radius<<" cms"<<endl;        
    }
    void setRadius(double radius){
        this->radius=radius;
    }
    void getHeight(){
        cout<<"Radius= "<<height<<" cms"<<endl;        
    }
    void setHeight(double height){
        this->height=height;
    }
    double calculateVolume(){
        double volume=3.14*radius*radius*height;
        cout<<"volume calculated is "<<volume<<" cubic cms"<<endl;
        return volume;
    }
   
    };
    double Cylinder::PI=3.14;

int main(){
    cout<<"hello"<<endl;
    Cylinder cy;
    // displaying initial radius and height of cylinder
    cout<<"initial radius and height of cylinder"<<endl;
    cy.getRadius();
    cy.getHeight();
    // user defined radius and height of cylinder
    cout<<"initial radius and height of cylinder"<<endl;
    cy.setRadius(12.5);
    cy.setHeight(5.5);
    // displaying user defined radius and height
    cy.getRadius();
    cy.getHeight();
    // finding volume of cylinder
    cy.calculateVolume();    
}








    // static int PI=3.14;



 // Cylinder(double r=0,double h=0):radius(r),height(h){
    //     cout<<"constructor"<<endl;
    // }
    
   
    
    // double setHeight(double height){
    //     this->height=height;
    // }