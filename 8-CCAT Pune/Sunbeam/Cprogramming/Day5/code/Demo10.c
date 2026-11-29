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

        //valid range => 1 to 7
        if user enter invalid input as per valid range then ?
        ans.  notify end user
    */

    printf("\n1.Sun\n2. Mon\n3.Tue\n4.Wed\n5.Thu\n6.Fri\n7.Sat");
    int ch;
    printf("\n Enter your choice");
    scanf("%d",&ch);//9   
    // switch(ch)//9==1=>0; 9==2=>0; 9==7=>0;
    //     {
    //     case 1:
    //         printf("\n Sun");
    //         break;//jump stmt
    //     case 2:
    //         printf("\n Mon");
    //         break;
    //     case 3:
    //         printf("\n Tue");
    //         break;
    //     case 4:
    //         printf("\n Wed");
    //         break;
    //     case 5:
    //         printf("\n Thus");
    //         break;
    //     case 6:
    //         printf("\n Fri");
    //         break;
    //     case 7:
    //         printf("\n Sat");
    //         break;
    //     default:
    //         printf("\n Invalid input...!");
    //     }
   
     switch(ch)//9==1=>0; 9==2=>0; 9==7=>0;
        {
         default:
            printf("\n Invalid input...!");
            break;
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
            break;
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

}