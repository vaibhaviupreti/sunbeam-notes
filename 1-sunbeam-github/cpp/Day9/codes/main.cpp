#include <iostream>
#include"Time.h"
using namespace std;
using namespace ntest; 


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
