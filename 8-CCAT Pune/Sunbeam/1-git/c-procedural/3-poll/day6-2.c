#include <stdio.h>
typedef enum { OFF, ON } State;
// values OFF=0, ON=1
int main()
{
    State s = ON; //enum var s with value ONX no...... it has value 1
    switch (s)//ON or 1 
    {
        case 0:
            printf("Off ");
            break;
        case 1:
            printf("On ");//prints on
            break;
        default:
            printf("Unknown ");
    }
    return 0;
}