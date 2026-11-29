#include <stdio.h>
#include <stdlib.h>

// node is created__________________________________________________________
typedef struct Node {
    int data;
    struct node * next; //self refrencing ptr
}node;

node * head = NULL; // pointer pointing to struct node

// declaring all functions___________________________________________________________________
node * create_new_node(int data);

// function_definitions__________________________________________________________

// creating new node
node * create_new_node(int data){
    // node n1 = {data,NULL}; // this will create a local variable and you need to :
    
    // create dynamic variable using malloc
    node * ptr = (node *) malloc(sizeof(node));

    // handle malloc return NULL behaviour
    if(ptr==NULL){
        printf("malloc execution failed\n");
        exit(1);
    }

    // if malloc returned some pointer holding adddress of the node, later stored in header or some node  
    ptr->data=data;
    ptr->next=NULL;

    return ptr;

    // In a linked list, an array of pointers to nodes can store references to each node, allowing direct access to specific nodes without traversing the list
}   
// _________________________main()___________________________________________

int main(){
    printf("\n\tLinkedList\n");
}