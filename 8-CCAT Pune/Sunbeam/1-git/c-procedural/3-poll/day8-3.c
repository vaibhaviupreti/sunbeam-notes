#include <stdio.h>

int fun(float a);

int main(void)
{
    static float x;
    x = (float)fun(100.51F); // assign return value of fun() to x
    // x = (float)1000;    // x = 1000.0

    printf(" x = %.f ", x);  // print x with 0 decimal places
    return 0;
}

int fun(float a)//100.51F
{
    return a == 100.51f ? 500.51 : 1000.1000;
    // a == 100.51f // == and ?: are at same level and resolved L-> R 
    // Seems equal, But due to float precision it likely fails, 
    // so 1000.1000 returned as 1000-int (return type of fn is int)

    //in some compilers like gcc it returns true value ie; 500
}



// | Concept                        | Explanation                            |
// | ------------------------------ | -------------------------------------- |
// | `float == float`               | Not reliable due to rounding/precision |
// On some compilers (like GCC on many systems), 
// this float comparison does work, and the condition is true.
// ---------------------------------------------------------------------------
// | `return float in int function` | Float is truncated to integer          |
// | Ternary operator               | `condition ? if_true : if_false`       |
// | `%.f` format                   | Prints float with **0 decimal digits** |


// 100.51     // this is a double (default)
// 100.51f    // this is a float (4 bytes)