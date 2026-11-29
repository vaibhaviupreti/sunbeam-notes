// 6. Does follwing code compile successfully

#include<stdio.h>
enum hello{sunbeam,pune,karad ; }; //; error - remove it
int main(){
enum hello a; //a declared
printf("%d",a); //a is not initialized
}

// Answers
// 1. No error
// 2. Error in the statement: {sunbeam,pune,karad; }; -answer
// 3. Error in the statement: enum hello a;
// 4. Error in the statement: printf(“%d”,a);