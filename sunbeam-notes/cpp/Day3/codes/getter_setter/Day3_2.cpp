#include<iostream> 
using namespace std; 

class Time 
{
    private: 
    int hrs; 
    int mins; 
    int secs; 
    public: 
    void input( void )
    {
        cout<<"Enter hrs , mins , secs"; 
        cin>>this->hrs>>this->mins>>this->secs; 
    }
    //facilitator 
    void display(void )
    {
        cout<<this->hrs<<":"<<this->mins<<":"<<this->secs<<endl; 
    }
    //setters / mutators 
    //this = &t1 
    void setHours(int hrs)
    {
        this->hrs = hrs; 
    }
    void setMins(int mins)
    {
        this->mins = mins; 
    }
    void setSecs(int secs)
    {
        this->secs = secs; 
    }
    //getter / inspector 
    int getHours(void)
    {
        return this->hrs; 
    }
    int getMins(void)
    {
        return this->mins; 
    }
    int getSecs(void)
    {
        return this->secs; 
    }
}; 
int main()
{
    Time t1; 
    //t1.hrs = 10; // hrs is private 
    t1.setHours(10); //t1.setHours(&t1 , 10);  
    t1.setMins(20); //t1.setMins(&t1 , 20); 
    t1.setSecs(30); //t1.setSecs(&t1,30); 
    //t1.display( ); 
    int hours = t1.getHours( ); // t1.getHours(&t1); 
    cout<<"hours : "<<hours<<endl; //10 
    return 0;
}

int main1()
{
    Time t1; 
    t1.input( ); 
    t1.display( ); 
    return 0;
}
