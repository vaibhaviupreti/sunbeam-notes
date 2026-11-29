#include <stdio.h>
int main()
{
int x = 4;
switch (x * 2,x/2) //8,2=2 last value is used
{
    case 2:// MATCHES
        printf("Sunbeam ");//prints this
    case 4:// falls through
        printf("Karad ");//this too
        break;
    case 8:
        printf("Hinjewadi ");
        break;
    default:
        printf("Market Yard");
        break;
}
return 0;
}