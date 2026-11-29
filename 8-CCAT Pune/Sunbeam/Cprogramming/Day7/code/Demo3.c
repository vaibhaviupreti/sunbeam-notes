#include<stdio.h>



int num4; //storage class=> global or extern  
             // storage => data section
            //default value=> zero
            //life span => Program level
            //scope => Program level
extern int num8;//ok//storage class=> global or extern  
             // storage => data section
            //default value=> zero
            //life span => Program level
            //scope => Program level
static int num6;//storage class => static
            // storage => data section
            //default value=> zero
            //life span => Program level
            //scope => limited

void hi()
{
    // printf("\n num1=%d",num1); // num1 is declared in different scope
    printf("\n num4=%d",++num4);//2//accessing the global var
    //printf("\n num5=%d ",num5);
    printf("\n num6 in hi()=%d ",num6);
}



// register int num3;//not ok
int main()
{
    auto int num7; //ok//storage class => auto / local
            // storage => stack section
            //default value=> garbage
            //life span => block level
            //scope => block level
   int num1;//storage class => auto / local
            // storage => stack section
            //default value=> garbage
            //life span => block level
            //scope => block level
    printf("\n num1=%d",num1);     
    
    register int num2;//storage class => register
            // storage => CPU register
            //default value=> garbage
            //life span => block level
            //scope => block level
    static int num5;//storage class => static
            // storage => data section
            //default value=> zero
            //life span => Program level
            //scope => limited

    printf("\n num2=%d",num2);
    //scanf("%d",&num2);//not ok => as num2  is register storage class;
    printf("\n num4=%d",++num4);//1 // accessing the global var
    hi();
    printf("\n Num5 in main()=%d",num5);
     printf("\n num6 in main()=%d ",num6);

}