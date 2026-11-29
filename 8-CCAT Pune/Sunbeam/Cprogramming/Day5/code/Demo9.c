#include<stdio.h>

//switch case
int main()
{

    //Q. Print menu of days of week 
    //and ask end user to select one of the day he/she want to display/pritn
    /*
        Menu
        1. Sun
        2. Mon
        3. Tue
        4. Wed
        5. Thu
        6. Fri
        7. Sat

        enter the your choice

    
    */

    printf("\n1.Sun\n2. Mon\n3.Tue\n4.Wed\n5.Thu\n6.Fri\n7.Sat");
    int ch;
    printf("\n Enter your choice");
    scanf("%d",&ch);//4    
    switch(ch)//4==1=> 0 ;4==2=>0;4==3=>0 ;4==4=>1 //case 4 will be selected and then in it will be execited
    {
        case 1:
            printf("\n Sun");
            break;//jump stmt
        case 2:
            printf("\n Mon");
            break;
        case 3:
            printf("\n Tue");
            break;
        case 4:
            printf("\n Wed");
            // break;
        case 5:
            printf("\n Thus");
            break;
        case 6:
            printf("\n Fri");
            break;
        case 7:
            printf("\n Sat");
            break;
    }
    // if(ch==1)
    // {
    //     printf("Sun");
    // }
    // else if(ch==2)
    // {
    //     printf("Mon");
    // }
    //  else if(ch==3)
    // {
    //     printf("Tue");
    // }

}