// structPointer.c
#include <stdio.h>

// creating struct...
struct node
{
    int data; //to hold data value
    struct node * next; //self ref struct ptr
};

int main(){
    
//     node1           node2          node3
//    ---------       ---------      ---------
//   |data|next|     |data|next|    |data|next|
//    ---------       ---------      ---------

    // make struct [its above main] to hold different kind of dataset into 1 data type struct

    // adding data to various struct/nodes 
    struct node node1={10,NULL};
    struct node node2={20,NULL};
    struct node node3={30,NULL};

    // linking nodes: adding next/address value after all nodes are created
    node1.next=&node2;
    node2.next=&node3;

    // testing data
    printf("\n");
    printf("node1: %d[%u]",node1.data,node1.next);
    printf("\n");
    printf("node2: %d[%u]",node2.data,node2.next);
    printf("\n");
    printf("node3: %d[%u]",node3.data,node3.next);
    printf("\n");
    printf("\n");
    printf("data in node 1: %d",node1.data);
    printf("\n");
    printf("data in node 2: %d",node1.next->data);
    printf("\n");
    printf("data in node 3: %d",node1.next->next->data);
    printf("\n");
    printf("\n");
    // another way in place of "->" is dereferencing
    printf("data in node 3: %d", (*( (*(node1.next)).next ) ).data);




}