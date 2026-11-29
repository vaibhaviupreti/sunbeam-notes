#include <stdio.h>
#include <stdlib.h>

// Node structure
typedef struct Node 
{    
    struct Node* next;
    int data;
    struct Node* prev;
}Node;

// Head pointer
Node* head = NULL;
//-------------------------------------------
Node* create_node(int data);
void add_at_pos(int data ,int pos);
void add_at_first(int data);
void add_at_last(int data);
void displayForward();
int count_list(void);

void del_at_first();
void del_at_last();
void del_at_pos(int pos);

//-----------------------------------------------

// Main function
int main() {
    // add_at_first(10);
    // add_at_first(20);
    // add_at_first(30);
    // displayForward();
    add_at_last(40);
    add_at_last(50);
    add_at_last(60);
    add_at_last(70);
    displayForward();
    // add_at_pos(25, 3);
    // displayForward();
    printf("Node Count: %d\n", count_list());
    // del_at_first();
    // displayForward();
    //del_at_last();
    displayForward();
    del_at_pos(3);
    displayForward();
    return 0;
}
//----------------------------------------------
// Function to delete from a specific position
void del_at_pos(int pos)
{
    if(pos ==1)
    {
        del_at_first();
        return;
    }
    else if(pos == count_list())
    {
        del_at_last();
        return;
    }
    else if(pos > 1 && pos < count_list())
    {
        struct Node* temp;
        struct Node* trav = head;
        int x = 1;
        
        while(x < pos - 1) 
        {
            trav = trav->next; // Move to the node before the target position
            x++;
        }
        
        temp = trav->next; // Store the node to be deleted
        trav->next = temp->next; // Bypass the node to be deleted
        temp->next->prev = temp->prev; // Set the previous node's next to the next node of the deleted node
        
        free(temp); // Free the memory of the deleted node
        temp = NULL; // Clear the pointer
        
        printf("Node at position %d deleted.\n", pos);
    }
    else
    {
        printf("Invalid Position..\n");
    }
}
//---------------------------------------------
void del_at_last() 
{
    if (head == NULL) {
        printf("List is empty!\n");
        return;
    }
    else
    {
        struct Node* trav = head;
        struct Node* temp;
        while (trav->next->next != NULL) 
        {
            trav=trav->next; // Move to the second last node  
        }
        
        printf("Deleting last node with data: %d\n", trav->data);
        temp=trav->next;   // Store the last node in temp
        trav->next = NULL; // Set the second last node's next to NULL
        free(temp); // Free the last node
        temp = NULL; // Clear the pointer
        
        printf("Last node deleted.\n");
    }
}
//----------------------------------------------
// Function to delete from the front
void del_at_first() 
{
    if (head == NULL) {
        printf("List is empty!\n");
        return;
    }
    else
    {
        struct Node* temp = head;
        temp->next->prev = NULL; // Set the next node's prev to NULL
        head = head->next;

        free(temp);
        temp = NULL; // Clear the pointer
        printf("Front node deleted.\n");
    }
}


//----------------------------------------
Node* create_node(int data)
{
    struct Node* temp = (struct Node*)malloc(sizeof(struct Node));
    if(temp == NULL)
    {
        printf("Malloc failed..\n");
        exit(1);
    }
    temp->prev = NULL;
    temp->data = data;
    temp->next = NULL;

    return temp;
}
//---------------------------------------
void add_at_pos(int data ,int pos)
{
    if(pos==1)
    {
        add_at_first(data);
        return;        
    }
    else if(pos == (count_list() + 1))
    {
        add_at_last(data);
        return;
    }
    else if(pos > 1 && pos <= count_list())
    {
        struct Node* newNode = create_node(data);
        struct Node* trav = head;
        int x = 1;
        while(x < pos - 1)
        {
            trav = trav->next;
            x++;
        }
        newNode->prev = trav;
        newNode->next = trav->next;
        trav->next = newNode;
        
    }
    else
    {
        printf("Invalid Position..\n");
    }
}

//----------------------------------------------
void add_at_first(int data)
{
    struct Node* newNode = create_node( data);
    
    if (head == NULL) 
    {
        head = newNode;
    } 
    else 
    {
        newNode->next=head;
        head->prev=newNode;
        head=newNode;
    }
}
//-----------------------------------------
// Function to insert at the end
void add_at_last(int data) 
{
    struct Node* newNode = create_node( data);
    
    if (head == NULL) 
    {
        head = newNode;
    } 
    else 
    {
        struct Node* trav = head;
        while (trav->next != NULL)
        {
            trav = trav->next;
        }
        trav->next = newNode;
        newNode->prev = trav;
    }
}

//-------------------------------------
// Function to display list forward
void displayForward() 
{
    struct Node* temp = head;
    printf("List   : \n");
    while (temp != NULL) {
        printf(" %d -> ", temp->data);
        temp = temp->next;
    }
    printf("\n");
}
//-------------------------------------
int count_list(void)
{
    int count = 0;
    struct Node* trav = head;
    while (trav != NULL) {
        count++;
        trav = trav->next;
    }
    return count;
}
