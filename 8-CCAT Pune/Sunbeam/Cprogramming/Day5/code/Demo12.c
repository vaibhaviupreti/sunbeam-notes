#include<stdio.h>

//switch case
int main()
{

    //Q. Print menu of days of week 
    //and ask end user to select one of the day he/she want to display/pritn
    /*
        Menu
        S. Sun
        M. Mon
        t. Tue
        W. Wed
        T. Thu
        F. Fri
        s. Sat

        enter the your choice

       
        if user enter invalid input as per valid range then ?
        ans.  notify end user
    */
    printf("\nS.Sun\nM. Mon\nt.Tue\nW.Wed\nT.Thu\nF.Fri\ns.Sat");
    char ch;
    scanf("%c",&ch);
    switch (ch)
    {
    case 'S':
        printf("\n Sun");
        /* code */
        break;
    case 'M':
        printf("\n Mon");
        break;
    case 't':
        printf("\n Tue");
        /* code */
        break;
    // case 'S': //not ok=> cause switch case doews not allow duplicate values for cases
    //     printf("\n Sun");
    //     /* code */
    //     break;
    case 'W':
        printf("\n Wed");
        /* code */
        break;
    case 'T':
        printf("\n Thus");
        /* code */
        break;
    case 'F':
        printf("\n Fri");
        /* code */
        break;
    case 's':
        printf("\n Sat");
        /* code */
        break;
     default:
        break;
    }
}