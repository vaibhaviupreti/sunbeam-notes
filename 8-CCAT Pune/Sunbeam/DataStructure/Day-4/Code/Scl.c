#include<stdio.h>
#include<stdlib.h>

typedef struct node
{
    int data;                  
    struct node *next;
}Node; // Node structure

Node *head =NULL;   // Head pointer
//---------------------------------------------
void display_list(void);
Node * create_node(int data);
void add_at_last (int data);
void add_at_first (int data);
//void add_at_pos (int data); //lab work


void del_at_last(void);
void del_at_first(void);
//void del_at_pos(void); //lab work




//-----------------------------------------------
int main()
{
    add_at_last(10);
    display_list();
     add_at_last(20);
    display_list();
     add_at_last(30);
    display_list();
    add_at_first (100);
    display_list();

    del_at_last();
    display_list();
    del_at_first();
    display_list();



    return 0;
}
//---------------------------------------------------
// void add_at_pos (int data, int pos)
// {
//     /*
//         Lab Work
//     */

// }
// void del_at_pos(int pos)
// {
//     /*
//         Lab Work
//     */
// }



//----------------------------------------------------
void del_at_first(void)
{
    if(head== NULL) // Check if the list is empty
    {
        printf("List is empty...\n");
        return;
    }
    else
    {
        Node *trav =  head;
        Node *temp;
        while(trav->next != head)// Traverse to the last node
        {
            trav=trav->next;
        }
        trav->next=head->next;// Point the last node's next to the second node
        temp=head;// Store the first node in temp
        head=head->next;// Move head to the second node
        free(temp);// Free the first node
        temp=NULL;
    }
}

//-----------------------------------------------------
void del_at_last(void)
{
    if(head== NULL)
    {
        printf("List is empty...\n");
        return;
    }
    else
    {
        Node *trav =  head;
        Node *temp;
        while(trav->next->next != head)
        {
            trav=trav->next;
        }
        temp = trav->next;
        trav->next=head;
        free(temp);
        temp=NULL;
    }
}
//--------------------------------------------------------
Node * create_node(int data)
{
    Node *temp = (Node*) malloc(sizeof(Node));
    if(temp == NULL)
    {
        printf("Malloc Failes...\n");
        exit(1);
    }
    temp->data=data;
    temp->next=NULL;

    return temp;
}
//------------------------------------------------------------
void add_at_first (int data)
{
    Node *newnode = create_node(data);

    if(head==NULL)
    {
        head=newnode;
        head->next=head;
        return;
    }
    else{
        Node *trav=head;
        while(trav->next != head)
        {
            trav=trav->next;
        }
        trav->next = newnode;
        newnode->next=head;
        head=newnode;
    }
} 


//----------------------------------------------------------
void add_at_last (int data)
{
    Node *newnode = create_node(data);

    if(head==NULL)
    {
        head=newnode;
        head->next=head;
        return;
    }
    else{
        Node *trav=head;
        while(trav->next != head)
        {
            trav=trav->next;
        }
        trav->next=newnode;
        newnode->next=head;
    }
} 
//----------------------------------------------------------
void display_list(void)
{
    if(head== NULL)
    {
        printf("List is empty..\n");
        return;
    }
    //printf("here-4\n");
    printf("List Data : \n");
    Node* trav= head;
    do
    {
        printf("%d -> ",trav->data);
         trav=trav->next;
    }while(trav !=   head  );
    printf("\n");

}

