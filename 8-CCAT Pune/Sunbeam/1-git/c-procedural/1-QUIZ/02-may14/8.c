// 8.

#include <stdio.h>

int main(){
    int n=200;
    if (n=1)//assigned 1 to n-true
        n=201; //reassigned n
    else
        n=202;
    if (n==202){ //n=201
        printf("%d ",n);
    }
    else
        printf("%d ",n); //201
    return 0;
}

// Answers
// 1. 202
// 2. 201-answer
// 3. 1
// 4. 200

// logic/concept: reassignment(easy question)