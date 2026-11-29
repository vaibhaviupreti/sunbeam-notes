//  Get the day name by day number starting from 0

#include <stdio.h>

int main(){
    int days;

    printf("enter the number of day to get the day name.\nDay starts from 0.\n\n");
    scanf("%d",&days);

    switch(days){
        case 0:
        printf("\nDay:Sunday");
        // break;

        case 1:
        printf("\nDay:Monday");
        break;

        case 2:
        printf("\nDay:Tuesday");
        break;

        case 3:
        printf("\nDay:Wednesday");
        break;

        case 4:
        printf("\nDay:Thursday");
        break;

        case 5:
        printf("\nDay:Friday");
        break;

        case 6:
        printf("\nDay:Saturday");
        break;

        default:printf("enter number between 0 to 6..");
        break;
    }
   
}