// let us consider record of 5 students having (roll_no,marks obtained in maths,science,hindi)
#include <stdio.h>

int main(){
    // declaring 2d array to store 5 rows and 4 columns(roll,marks1,marks2,marks3)
    int sarr [5][4] = {100,80,90,88, 200,96,89,45, 300,78,99,96, 300,78,99,96, 300,78,99,96};
    //row_no:         [0]           [1]           [2]           [3]            [4]
    // int s_report = 
    for(int row=0;row<5;row++){
        printf("\nStudent 1 record:   ");
        for(int col=0;col<4;col++){
            printf("%d  ",sarr[row][col]);
        }
        
    }


}