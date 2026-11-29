// Q2. Imagine a tollbooth at a bridge. Cars passing by the booth are expected to pay a fifty cent toll.
// Mostly they do, but sometimes a car goes by without paying.
// The tollbooth keeps track of the number of cars that have gone by and of the total amount of money collected. Model this tollbooth with a class called tollbooth. 
// The two data items are a type unsigned int to hold the total number of cars, and a type double to hold the total amount of money collected
// A constructor initializes all data members to 0. 
// A member function called payingCar() increments the car total and adds 0.50 to the cash total. An other function, called nopayCar() increments the car total but adds nothing to the cash total. 
// Finally, a m ember function called printOnConsole() displays the two totals and number of paying as well as non paying cars total.
#include<iostream>
using namespace std;
class tollbooth{
    unsigned int totalCars;
    unsigned int payingCars;
    unsigned int nonPayingCars;
    double tollAmt;
    public:
    tollbooth(){
        totalCars=0,payingCars=0;nonPayingCars=0;tollAmt=0;
    }
    void payingCar(){
        tollAmt+=0.50;
        totalCars++;
        payingCars++;
    }
    void nopayCar(){
        totalCars++;
        nonPayingCars++;
    }
    void printOnConsole(){
        cout<<"cars: "<<totalCars<<endl;
        cout<<"Paying cars: "<<payingCars<<endl;
        cout<<"Non-paying cars: "<<nonPayingCars<<endl;
        cout<<"Total Toll Cash: "<<tollAmt<<endl;
    }

};

int main(){
    tollbooth test;
    test.payingCar();
    test.payingCar();
    test.payingCar();
    test.payingCar();
    test.payingCar();
    test.payingCar();
    test.nopayCar();
    test.payingCar();
    test.nopayCar();
    test.nopayCar();
    test.nopayCar();
    test.printOnConsole();
    return 0;
    
}