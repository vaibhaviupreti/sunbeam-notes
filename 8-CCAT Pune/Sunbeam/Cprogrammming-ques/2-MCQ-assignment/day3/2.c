// 2.
#include<stdio.h>
int main ()
{
printf ("sunbeam\r%d", sizeof (2+3.5)); //8unbeam 
return 0;
}

// A) sunbeam8
// B) 8unbeam -Answer
// C) 4unbeam
// D) sunbeam

// sunbeam
// \r brings cursor at 1st position**
// size:8 overwrites S
// output: 8unbeam