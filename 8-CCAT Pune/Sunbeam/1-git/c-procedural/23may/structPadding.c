#include <stdio.h>
#include <conio.h>
  struct student{
        // int rollNo; //Max Students 15=> (signed_byte)1111=> 5 bits needed 
        // int-4*8=32 bits allocated=>5bits used and others
        unsigned int rollNo:5; //asking 5 bits memory only
        // char section;//1B
        // char section2;//1B
        // char section3;//1B
        // char section4;//1B
        // double marks;//8B
    };

int main(){
    // struct student std[3]={{15,'A',86.22223},   { 14,'A',86.23},   { 13,'A',86.23}};
    struct student std={16};
    printf("size of structure %d",sizeof(std)); //how size depends upon processor..allocating memory in multiples of 4
    
  

}