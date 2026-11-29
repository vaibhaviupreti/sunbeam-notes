#include<stdio.h>
static int num=8; //static preserves value
// value passed: 8,6,4,2,0,-2

int main(void)
{
    if(num<0) //-2<0 true
    {
        return 0; //return control from main
    }
    else if(num%2==0) 
    {
        num--; //7 5 3 1 -1
        printf("%3d,",num-=1); //6 4 2 0 -2
    }
    else
    {
        printf("%3d,",num-=2); 
    }

    main();//control is here
    //After the recursive main() call finishes (because the base case num < 0 was hit),
    
    //  control comes back to the previous main(), and then that main() finishes by running return 0;.
    return 0;
}

// 6

// The static keyword preserves
// ---------------------------- 
// the value of num between multiple function calls, including recursive calls to main().

//Without static:
//Then every time main() is called, a new num would be created with value 8, and the recursion would become infinite — because num never reduces below 0. ❌
