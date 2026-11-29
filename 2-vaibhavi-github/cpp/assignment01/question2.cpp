// Q2. Write a menu driven program for Date in a CPP language using structure and also using class.
// Date is having data members
// day, month, year. Implement the following functions.
// void initDate();
// void printDateOnConsole();
// void acceptDateFromConsole();
// bool isLeapYear();
// void initDate(struct Date* ptrDate);
// void printDateOnConsole(struct Date* ptrDate);
// void acceptDateFromConsole(struct Date* ptrDate);

#include <iostream>
using namespace std;

struct Date1 {
    int day,month,year;
    void initDate(){day=3;month=9;year=2025;}
    void printDateOnConsole(){cout<<day<<"-"<<month<<"-"<<year<<endl;}
    void acceptDateFromConsole(){cin>>day>>month>>year;}
};

class Date2 {
    int day,month,year;
public:
    void initDate(){day=3;month=9;year=2025;}
    void printDateOnConsole(){cout<<day<<"-"<<month<<"-"<<year<<endl;}
    void acceptDateFromConsole(){cin>>day>>month>>year;}
};

int main(){
    int ch; Date1 d1; Date2 d2;
    // while(true){
        cout<<"1.Init Struct\n2.Print Struct\n3.Accept Struct\n4.Init Class\n5.Print Class\n6.Accept Class\n7.Exit\n";
        cin>>ch;
        switch(ch){
            case 1:d1.initDate();break;
            case 2:d1.printDateOnConsole();break;
            case 3:d1.acceptDateFromConsole();break;
            case 4:d2.initDate();break;
            case 5:d2.printDateOnConsole();break;
            case 6:d2.acceptDateFromConsole();break;
            case 7:return 0;
        }
    // }
}
