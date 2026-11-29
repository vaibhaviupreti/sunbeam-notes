// void initDate(struct Date* ptrDate);
// void printDateOnConsole(struct Date* ptrDate);
// void acceptDateFromConsole(struct Date* ptrDate);

#include <iostream>
using namespace std;

//creating structure 
struct Date
{
    int day;
    int month;
    int year;
};

// function declarations
void initDate(struct Date *ptrDate);
void printDateOnConsole(struct Date* ptrDate);
void acceptDateFromConsole(struct Date* ptrDate);

// function definitions
void initDate(struct Date *ptrDate){
    ptrDate->day=3;
    ptrDate->month=9;
    ptrDate->year=2025;
    cout<<"Date is initiated successfully!"<<endl;
}
void printDateOnConsole(struct Date* ptrDate){
    cout<<"Date initialized: "<<ptrDate->day<<"-"<<ptrDate->month<<"-"<<ptrDate->year<<"."<<endl;
};

void acceptDateFromConsole(struct Date* ptrDate){
    cout<<"enter day ";
    cin>>ptrDate->day;
    cout<<"enter month ";
    cin>>ptrDate->month;
    cout<<"enter year ";
    cin>>ptrDate->year;
    cout<<"user input taken successfully";
}


int main(){
    int userChoice;
    cout<<"Select one choice\n"<<"1. Initialize Date\n"<<"2. Print Date On Console\n"<<"3. Accept Date From Console\n"<<"4. Exit\n";
    cin>>userChoice;
    cout<<"you entered "<<userChoice<<endl; 

    Date ptrDate;

    switch(userChoice){
        case 1:
           initDate(&ptrDate);
           break;
        case 2:
           initDate(&ptrDate);
           printDateOnConsole(&ptrDate);
           break;
        case 3:
           acceptDateFromConsole(&ptrDate);
           break;
        case 4:
            cout<<"exiting now";
            exit(0);
            break;
        default:
        cout<<endl<<"You have entered an out of range value."<<endl;            
    }
}