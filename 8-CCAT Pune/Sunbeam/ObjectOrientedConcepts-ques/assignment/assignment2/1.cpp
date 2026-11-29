// Q1: create TDate class having data member day ,month , year
// and following functions

// TDate();
// TDate(int day,int month,int year);
// AcceptDate();
// PrintDate_dd-mm-yyyy();    //Ex = 2-5-2022
// PrintDate_dd-month-yyyy(); //Ex = 2-May-2022
// bool ValidateDate();

#include <iostream>
using namespace std;

class TDate{
    private:
    int day;
    int month;
    int year;

    public:
    // default constructor
    TDate(): day(1),month(1),year(2000){}
    // parameterized constructor
    TDate(int dd,int mm,int yy): day(dd),month(mm),year(yy){}
    
    void AcceptDate(){
        cout<<"Enter a date, month number, and year (in digits) you want to print."<<endl;
        cin>>day>>month>>year;
    }
    
    void PrintDate_dd_mm_yyyy(){ //Ex = 2-5-2022
        cout<<"PrintDate_dd_mm_yyyy"<<endl;
    }    
    
    void PrintDate_dd_month_yyyy()  //Ex = 2-May-2022
    {
        cout<<"PrintDate_dd_mm_yyyy"<<endl;
    }
    
    bool ValidateDate(){
        return 1;
    }

    ~ TDate(){}

};//end of the class

int main()
{
    TDate d1;
    d1.AcceptDate();
}
