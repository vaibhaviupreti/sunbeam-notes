extern tells the compiler:

“There is a variable named num declared somewhere else in the program.”

So it doesn’t define a new variable, just references an existing one.

int num = 3;  // Global variable defined after main
---------------------------------------
Concept	Explanation
extern int num	Refers to a global variable declared outside main

static int i	illegal in C
if outside loop-Retains value between calls (here it’s just a loop counter)
