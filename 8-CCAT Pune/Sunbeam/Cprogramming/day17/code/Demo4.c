#include<stdio.h>

struct node
{
    int data; //to hold the value of data
    struct node * next; //self ref. struct pointer
};

int main()
{

        struct node node1={10,NULL};
        struct node node2={20,NULL};
        struct node node3={30,NULL};
        node1.next=&node2;
        printf("\n node2 data through node1=%d",node1.next->data);//20
        node2.next=&node3;
        printf("\n node 3 data through node1 to node2 to node3=%d",node1.next->next->data);//30

}