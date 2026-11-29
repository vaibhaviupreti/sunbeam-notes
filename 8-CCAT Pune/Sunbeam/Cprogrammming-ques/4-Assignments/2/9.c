// write a prog to display no of days in the given month and year using:
// a. if else ladder
// b. logical operators

// months input:
//  invalid/others||month==jan||month==feb||month==mar||month==apr||month==may||month==jun||month==jul||month==aug||month==sep||month==oct||month==nov||month==dec.

#include <stdio.h>

int main()
{
    int month, year;
    printf("enter month and year: ");
    scanf("%d%d", &month, &year);
    if(year%4==0){
        printf("\n%d is a leap year.\n",year);
    }
    else{printf("\n%d is a non leap year.\n",year);}

    // checking all together
    if (year%4 == 0)
    {
        if (month == 9 || month == 4  || month == 6 || month == 11)
        {
            printf("\nnumber of days is : 31\n");
        }
        else if(month == 2){
            printf("\nthe Number of days: 29\n");
        }
        else{
            printf("\nthe Number of days: 30\n");
        }
    }
    else
     {
        if (month == 9 || month == 4  || month == 6 || month == 11)
        {
            printf("\nnumber of days is : 31\n");
        }
        else if(month == 2){
            printf("\nthe Number of days: 28\n");
        }
        else{
            printf("\nthe Number of days: 30\n");
        }
    }
}