#include<stdio.h>

//structure in CPP
struct time
{
    //elements of struct time or members of time struct
    private://access specifier//Members of struct and class are Accessible only within the struct

        int hr; //data member of struct time
        int min;//data member of struct time
        int sec;//data member of struct time
    public: //access specifier //Members of struct are Accessible  Accessible within & outside struct 
        //member function
        void accept()
        {
            printf("\n Enter the value for hr=");
            scanf("%d",&hr);
            printf("\n Enter the value for min=");
            scanf("%d",&min);
            printf("\n Enter the value for sec=");
            scanf("%d",&sec);
        }

        //member function
        void display()
        {
            printf("\n time=%d-%d-%d",hr,min,sec);
        }
};

// //global function
// void accept(struct time * ptr)//call by address
// {
//     printf("\n Enter the value for hr=");
//     scanf("%d",&ptr->hr);// we are directly accessing the elements/ members of struct time out side the struct
//     printf("\n Enter the value for min=");
//     scanf("%d",&ptr->min);// we are directly accessing the elements/ members of struct time out side the struct
    
//     printf("\n Enter the value for sec=");
//     scanf("%d",&ptr->sec);// we are directly accessing the elements/ members of struct time out side the struct

// }

// //global function
// void display(struct time tm)//pass by value
// {
//     printf("\n time=> %d:%d:%d",tm.hr,tm.min,tm.sec);// we are directly accessing the elements/ members of struct time out side the struct
// }

int main()
{
    struct time tm;//variable of struct time
    //Q. how to access the member funvtion of strct time
    tm.accept(); //calling member function of struct time
    tm.display();//calling member function of struct time

    // accept(&tm); //pass by address
    // display(tm); //pass by value
}