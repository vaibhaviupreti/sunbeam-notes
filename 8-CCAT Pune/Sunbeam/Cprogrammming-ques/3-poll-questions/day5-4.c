#include <stdio.h>
int main()
{
    int var1=1,var2=0; //var1=1  var2=0| -1
    int var;
    (var = ((var1,var2)?var1++:var2--)); 
    //extra () make no changes
    // (var = (0 ? var1++ : var2--));
    //var=var2-- => 0 //post dec
    printf("var1=%d var2=%d var=%d",var1, var2, var);//1 -1  0
    return 0;
}