// 1.
// What will be the output of the following C code?

int main () {
int i; //i=G
float arr [5] = {5.2,2.2}; //0 at other places
for (i = 0; i < 5; i++) //loop 5times  i=0
printf ("%.1f ", arr[i]);
return 0;
}

// A) 5.2, 2.2
// B) 5.2, 2.2, 0.0, 0.0, 0.0 //straight forward execution of array with loop
// C) 5.2, 2.2, (garbage), (garbage), (garbage)
// D) (garbage), (garbage), (garbage), 2.2, 5.2
// Answer: B