#include <stdio.h>
int main()
{
int x = 0; //0
switch (x)//0
{
    case 0:
        printf("PG-DAC "); //1st print
    case 1:
        printf("PG-DBDA ");//2nd Print
    case 2:
        printf("PG-DITISS ");//3rd print
    default:
        break; //breaks flow
        printf("PG-DMC ");
        break;
}
return 0;
}