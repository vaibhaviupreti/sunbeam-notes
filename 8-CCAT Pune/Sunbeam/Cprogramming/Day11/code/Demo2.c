#include<stdio.h>
//command line argument=>passing argument to the main function from terminal

// int hi(int n1)
// {
//     printf("\n n1=%d",n1);
// }
// to pass command line argument to main function
//.\a.exe 10 20
// argv[0]=".\a.exe"=>name of prg
// argv[1]="10";
// argv[2]="20";

int main(int argc, char * argv[])
{
    //argc=>It is number(count) of arguments passed to the
    // Main function
    // argv[]=>Contain command line argument passed
    // To main function
    //argv[0]=>1st ele in agrv=> name of program or path+name of program always
    //argv[1]=> actual command line argument
    printf("argc=%d",argc);
    printf("\nargv[0] 1st cmd arg=>%s", argv[0]);//a.exe => string
    printf("\n argv[1] 2nd cmd arg=>%s",argv[1]);//10 => string
    printf("\n argv[2] 3rd cmd arg=>%s",argv[2]);//20 => string
    // printf("\n argv[1] 2nd cmd arg=>%d",argv[1]); //not ok
    //  printf("\n argv[2] 2nd cmd arg=>%d",argv[2]);//not ok
    //Q. Add 10 and 20
    int sum= atoi(argv[1]) + atoi(argv[2]);
             //int 10      +  int  20      => 30
    printf("\n sum=%d",sum);//30
}



//entry point function
// int main()
// {
//    hi(123);  //calling the function hi and passing an argument to it

// }