#include<stdio.h>

//enum:- user defined data type, used to represent meaningful value

// enum week{SUN, MON, TUE, WED, THU, FRI, SAT};
//        //  0    1    2    3    4   5     6   

// enum week{SUN=1, MON, TUE, WED, THU, FRI, SAT};
       //   1    2    3    4     5    6    7   

//in enum element may have '-ve' value and value of enum element can be duplicate, but if you are using
//combination of enum with switch case it would show error in switch cse as switch case does not allow 
//duplicate value.
enum week{SUN=-2, MON, TUE, WED=-2, THU, FRI, SAT};
       //  -2      -1   0    -2     -1    0   1 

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

       
        if user enter invalid input as per valid range then ?
        ans.  notify end user
    */
    printf("\n1.Sun\n2. Mon\n3.Tue\n4.Wed\n5.Thu\n6.Fri\n7.Sat");
    //int ch;
    enum week ch;//ch is of type(data type) enum week or ch is variable of enum week
    
    printf("\n enter your choice=");
    scanf("%d",&ch);//5 //as enum is int internaly
    switch (ch)//5
    {
    case SUN://5==1 => 0
        printf("\n Sun");
        /* code */
        break;
    case MON://5==2 => 0
        printf("\n Mon");
        break;
    case TUE://5==3 => 0
        printf("\n Tue");
        /* code */
        break;
    // case 'S': //not ok=> cause switch case doews not allow duplicate values for cases
    //     printf("\n Sun");
    //     /* code */
    //     break;
    case WED://5==4 => 0
        printf("\n Wed");
        /* code */
        break;
    case THU://5==5 => 1
        printf("\n Thus");
        /* code */
        break;
    case FRI:
        printf("\n Fri");
        /* code */
        break;
    case SAT:
        printf("\n Sat");
        /* code */
        break;
     default:
        break;
    }
    printf("\n sizeof enum week=%d",sizeof(enum week));//4 //as enum is int internaly
}