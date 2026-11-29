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
    void accept( void )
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
class Customer 
{
    private: 
    string name; 
    int empid; 
    Date *dob; // Association -- aggregation -- loose-coupling 
    public: 
    Customer(void ) : name("") , empid(0) , dob(NULL)
    {   }
    Customer(string name , int empid) : name(name) , empid(empid)
    {
        dob = NULL; 
    }
    Customer(string name , int empid , int day , int month , int year) : Customer(name,empid)
    {
        dob = new Date(day,month,year); 
    }
    void acceptCustomer( )
    {
        cout<<"Name : "; 
        cin>>name; 
        cout<<"Empid : "; 
        cin>>empid; 
        cout<<"Date : "<<endl; 
        this->acceptDate( ); 
    }
    void acceptDate( void )
    {
        if(dob!=NULL)
        {
            delete dob; 
            dob = NULL; 
        }
        dob = new Date(); 
        dob->accept( ); 
    }
    void printCustomer( )
    {
        cout<<"Name : "<<name<<endl; 
        cout<<"Empid : "<<empid<<endl; 
        if(dob!=NULL)
        {
            dob->printDate( ); 
        }
    }
    ~Customer( )
    {
        if(dob!=NULL)
        {
            delete dob; // to avoid memory leakage 
            dob = NULL; // to avoid dangling pointer 
        }
    }
}; 
int main()
{
    Customer c1; 
    c1.acceptCustomer( ); 
    c1.printCustomer( ); 
    return 0;
}

int main2()
{
    Customer c2("Rohan",1,1,1,2000); 
    c2.printCustomer( ); 
    return 0;
}

int main1()
{
    Customer c1; 
    c1.printCustomer( ); 
    return 0;
}
