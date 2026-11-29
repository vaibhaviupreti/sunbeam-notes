#include<stdio.h>
//structure in C Programming language
struct time
{
    //elements of struct time or members of time struct
    int hr;
    int min;
    int sec;
    //member functions are not allowed in struct of C Programming
    // void accept()
    // {
    //     printf("\n Enter the value for hr=");
    //     scanf("%d",&hr);
    //     printf("\n Enter the value for min=");
    //     scanf("%d",&min);
    //     printf("\n Enter the value for sec=");
    //     scanf("%d",&sec);
    // }

    // //member function
    // void display()
    // {
    //     printf("\n time=%d-%d-%d",hr,min,sec);
    // }

};

//global function
void accept(struct time * ptr)//call by address
{
    printf("\n Enter the value for hr=");
    scanf("%d",&ptr->hr);// we are directly accessing the elements/ members of struct time out side the struct
    printf("\n Enter the value for min=");
    scanf("%d",&ptr->min);// we are directly accessing the elements/ members of struct time out side the struct
    
    printf("\n Enter the value for sec=");
    scanf("%d",&ptr->sec);// we are directly accessing the elements/ members of struct time out side the struct

}

//global function
void display(struct time tm)//pass by value
{
    printf("\n time=> %d:%d:%d",tm.hr,tm.min,tm.sec);// we are directly accessing the elements/ members of struct time out side the struct
}

int main()
{
    struct time tm;
    accept(&tm); //pass by address
    display(tm); //pass by value
    
}