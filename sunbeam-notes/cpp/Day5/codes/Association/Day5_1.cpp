#include<iostream> 
using namespace std; 
class Date 
{
    private: 
    int day; 
    int month; 
    int year; 
    public: 
    Date(void ) : day(0) , month(0) , year(0)
    {   }
    Date(int day , int month , int year) : day(day) , month(month) , year(year)
    {   }
    void acceptDate( void )
    {
        cout<<"Day : "; 
        cin>>day; 
        cout<<"Month : "; 
        cin>>month; 
        cout<<"year : "; 
        cin>>year; 
    }
    void printDate( void )
    {
        cout<<"Day : "<<day<<endl; 
        cout<<"Month : "<<month<<endl; 
        cout<<"Year : "<<year<<endl; 
    }
}; 
class Employee
{
    private: 
    string name; //24 bytes 
    int empid; // 4 bytes 
    double salary; // 8 bytes 
    Date joinDate;//12 bytes  // Association 
    public: 
    Employee( void ) : name(" ") , empid(0) , salary(0.0) , joinDate( )
    {   }
    Employee(string name , int empid , double salary, Date joinDate) : name(name) , empid(empid) , salary(salary) , joinDate(joinDate)
    {   }
    Employee(string name , int empid , double salary , int day , int month , int year) : name(name) , empid(empid) , salary(salary) , joinDate(day,month,year)
    {   }
    void acceptEmployee( void )
    {
        cout<<"Name : "; 
        cin>>name; 
        cout<<"Empid : "; 
        cin>>empid; 
        cout<<"Salary : "; 
        cin>>salary; 
        cout<<"Date : "<<endl;
        this->joinDate.acceptDate( );  

    }
    void printEmployee( void )
    {
        cout<<"Name : "<<name<<endl; 
        cout<<"Empid : "<<empid<<endl; 
        cout<<"Salary : "<<salary<<endl; 
        cout<<"Date :" <<endl; 
        this->joinDate.printDate( ); 

    }

}; 
int main()
{
    Employee e; 
    e.acceptEmployee( ); 
    e.printEmployee( );  

    return 0;
}

int main6()
{
    Employee e("Pratik",1,1000.00,1,1,2020); 
    e.printEmployee( ); 
    return 0;
}

int main5()
{
    Date dt1(1,1,2020);
    Employee e("Rohan",1,1000.00,dt1);  
    e.printEmployee( ); 
    return 0;
}

int main4()
{
    Employee e1; 
    e1.printEmployee( ); 
    return 0;
}

int main3()
{
    Date dt1; 
    dt1.acceptDate( ); 
    dt1.printDate( ); 
    return 0;
}

int main2()
{
    Date dt1(1,1,2020); 
    dt1.printDate( ); 
    return 0;
}

int main1()
{
    Date dt1; 
    dt1.printDate( ); 
    return 0;
}
