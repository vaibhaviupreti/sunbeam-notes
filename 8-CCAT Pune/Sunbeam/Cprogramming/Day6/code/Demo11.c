#include<stdio.h>
//continue :- 
int main()
{

    int i;
    for(i=0;i<10;i++)
    {
        printf("\n Sunbeam Pune");
        printf("\n Sunbeam Karad\n");
        continue;//jump stmt, it will skip the after continue, it will
        //not terminate the current loop  
        printf("\n Sunbeam Kolhapur"); // will never be executed 
        printf("\n Sunbeam Satara");// will never be executed
    }

}

