#include <iostream>
using namespace std;

namespace ntest
{
    class Time
    {
    private:
        int hrs;
        int mins;
        int secs;

    public:
        // Declaration
        void input(void);
        // facilitator
        void display(void);
        // setters / mutators
        // this = &t1
        void setHours(int hrs);
        void setMins(int mins);
        void setSecs(int secs);
        // getter / inspector
        int getHours(void);
        int getMins(void);
        int getSecs(void);
        void incSecs(void);
    };
}
using namespace ntest; 
void Time ::input(void)
{
    cout << "Enter hrs , mins , secs";
    cin >> this->hrs >> this->mins >> this->secs;
}
// facilitator
void Time ::display(void)
{
    cout << this->hrs << ":" << this->mins << ":" << this->secs << endl;
}
// setters / mutators
// this = &t1
void Time ::setHours(int hrs)
{
    this->hrs = hrs;
}
void Time ::setMins(int mins)
{
    this->mins = mins;
}
void Time ::setSecs(int secs)
{
    this->secs = secs;
}
// getter / inspector
int Time ::getHours(void)
{
    return this->hrs;
}
int Time ::getMins(void)
{
    return this->mins;
}
int Time::getSecs(void)
{
    return this->secs;
}
void Time ::incSecs(void)
{
    this->secs++;
    if (this->secs == 60)
    {
        this->secs = 0;
        this->mins++;
        if (this->mins == 60)
        {
            this->mins = 0;
            this->hrs++;
            if (this->hrs == 24)
            {
                this->hrs = 0;
            }
        }
    }
}
int main()
{
    Time t1;
    t1.setHours(20);
    t1.setMins(59);
    t1.setSecs(59);
    t1.incSecs();
    t1.display();
    return 0;
}

int main2()
{
    Time t1;
    t1.setHours(1);
    t1.setMins(1);
    t1.setSecs(1);
    t1.incSecs();
    t1.display();
    return 0;
}

int main1()
{
    Time t1;
    // t1.hrs = 10; // hrs is private
    t1.setHours(10); // t1.setHours(&t1 , 10);
    t1.setMins(20);  // t1.setMins(&t1 , 20);
    t1.setSecs(30);  // t1.setSecs(&t1,30);
    // t1.display( );
    int hours = t1.getHours();           // t1.getHours(&t1);
    cout << "hours : " << hours << endl; // 10
    return 0;
}
