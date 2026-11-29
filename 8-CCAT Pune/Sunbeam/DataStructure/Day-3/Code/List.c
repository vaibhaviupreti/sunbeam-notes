#include<stdio.h>
#include<stdlib.h>
//------------------------------------------------
typedef struct demo1
{
    int data;
    struct demo1 *next;
    //node *next;
}node;

node *head = NULL;


//------------------------------------------------
void add_at_last(int data);
node* create_node(int data);
void display_list(void);
void add_at_first(int data);
int count_list(void);
void add_pos( int data , int pos);



//------------------------------------------------
int main()
{
    add_at_last(10);
    add_at_last(20);
    add_at_last(30);
    add_at_last(40);
    //display_list();
    count_list();

    add_pos( 555, 3);
    display_list();
    count_list();

    return 0;
}

//---------------------------------------------------
node* create_node(int data)
{
    printf("here-1\n");
    node *ptr = (node *)malloc(sizeof(node));
    if(ptr == NULL)
    {
        printf("malloc falied...\n");
        exit(1);
    }
    ptr->data=data;
    ptr->next=NULL;

    return ptr;
}
//---------------------------------------------------
void add_at_first(int data)
{
    node* temp  = create_node(data);
    if(head == NULL)
    {
        head = temp;
        return ;
    }
    temp->next=head;
    head=temp;
}

//------------------------------------------------------
void add_at_last(int data)
{
    node* temp  = create_node(data);
    printf("here-2\n");

    if(head == NULL)
    {
        head = temp;
        return ;
    }

    node* trav= head;
    while(trav-> next !=   NULL)
    {
        trav=trav->next;
    }
    trav->next= temp;// 200
    printf("here-3\n");

}
//--------------------------------------------------------------
void display_list(void)
{
    printf("here-4\n");
    printf("List Data : \n");
    node* trav= head;
    while(trav !=   NULL)
    {
        printf("%d -> ",trav->data);
         trav=trav->next;
    }
    printf("\n");

}
//----------------------------------------------------------

int count_list(void)
{
    int cnt=0;
    node* trav= head;
    while(trav !=   NULL)
    {
        cnt++;
        trav=trav->next;
    }
    printf("Node count : %d \n",cnt);
    return cnt;
}
//-------------------------------------------------------------

//               5         3
void add_pos( int data , int pos)
{
    // //   -1          8          5
    // if ( pos < 1 || pos > (count_list() + 1)  )
    // {
    //     printf("Invalid Positon...");
    //     return;
    // }
    if(pos == 1 )
    {
        add_at_first(data);
    }
    //       3       5
    else if( pos == (count_list() + 1) )
    {
        add_at_last(data);
    }
    else
    {    //                          555
        node* temp  = create_node(data);
        node *trav = head;
        int x = 1;
        //    1 <   2
        while(x < pos-1 )
        {
            trav=trav->next;
            x++;
        }
        temp->next=trav->next;
        trav->next=temp;
    }
}
