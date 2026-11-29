#include <stdio.h>
#include <stdlib.h>

//note: cannot declare function above struct

typedef struct node 
{
    /* data */
    int data;
    struct node *next;
}Node;

Node *head=NULL;

// function declaration
Node * create_node(int data);
int add_at_last(int data);
int add_at_first(int data);
void display_list(void);
void del_at_last(void);
void del_at_first(void);


int main(){
    add_at_last(10);
    add_at_last(20);
    add_at_last(30);
    add_at_first(88);
    display_list();
    
    // printf("\ndel last operation\n");

    // del_at_last();
    // display_list();

    printf("\ndel first operation\n");
    
    del_at_first();
    display_list();
    return 0;
}

//malloc ptr in heap :
Node * create_node(int data){
    // heap section mein node create
    Node * temp = (Node*) malloc(sizeof(Node));
    if (temp==NULL){
        printf("maloc fails");
        exit (1);
    }
    temp->data=data;
    temp->next=NULL;
    return temp;
}

// display
// void display_list(void)
// {
//     if(head==NULL){
//         printf("list is empty");
//     }
//     printf("List Data : \n");
//     Node * trav= head;
    
//     while(trav->next !=   head)
//     {
//         printf("%d -> ",trav->data);
//         trav=trav->next;
//     }
//     printf("\n");

// }

void display_list(void) {
    if (head == NULL) {
        printf("List is empty\n");
        return;
    }
    printf("List Data : \n");
    Node *trav = head;
    do {
        printf("%d -> ", trav->data);
        trav = trav->next;
    } while (trav != head);
    printf("\n");
}


int add_at_last(int data){
    //first create node
    Node *newnode = create_node(data);
    if(head==NULL){
        head=newnode;
        head->next=head;
        // head->next=newnode; //try this
    }
    else{
        Node * trav=head;
        while(trav->next!=head){
            trav=trav->next;
        }
        trav->next=newnode; //newnode is temp
        newnode->next=head;
    }
}


// add_at_first: we need to traverse the last node to get head address
// trav->next=newnode
// newnode->next=head
//head=newnode

int add_at_first(int data){
    Node *newnode = create_node(data);
    if(head==NULL){
        head=newnode;
        head->next=head;
        // head->next=newnode; //try this
    }else{
         Node * trav=head;
         while(trav->next!=head){
             trav=trav->next;
         }
         trav->next=newnode; //newnode is temp
         newnode->next=head;
         head=newnode; //this is the new line added in add at first
    }

}

// delete at last
void del_at_last(void){
    if(head==NULL){
        printf("nothing to delete");
    }
    Node * trav=head;
    while(trav->next->next != head){
        trav=trav->next;
    }
    Node * temp = trav->next; //temporary pointer
    trav->next=head;
    free(temp);
    temp=NULL;
}

// delete at first
// void del_at_first(void){
//     if(head==NULL){
//         printf("nothing to delete");
//     }
//     Node * trav=head;
//     while(trav->next->next != head){
//         trav=trav->next;
//     }
//     Node * temp = trav->next; //temporary pointer
//     // trav->next=head->next;
//     trav->next=head->next;
//     temp=head;
//     head=head->next;

//     free(temp);
//     temp=NULL;
// }
// there is some error in above code:
// new code
void del_at_first(void){
    if(head==NULL){
        printf("nothing to delete");
        return;
    }
    // Node * trav=head;
    Node *temp = head; // Store head to free
    if(head->next==head){
        head=NULL;
    }else{
        // while(trav->next->next != head){
        //     trav=trav->next;
        // }
        // Node * temp = trav->next; 
        // trav->next=head->next;
        // temp=head;
        // head=head->next;
        // free(temp);
        // temp=NULL;
        Node *trav = head;
        while (trav->next != head) { // Find last node
            trav = trav->next;
        }
        trav->next = head->next; // Link last to new head
        head = head->next; // Update head
    }
    free(temp); // Free old head
    temp = NULL;   
}