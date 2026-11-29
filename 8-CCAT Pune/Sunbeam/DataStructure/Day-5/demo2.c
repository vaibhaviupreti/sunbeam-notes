#include<stdio.h>

#define SIZE 5

struct queue
{
    int arr[SIZE];
    int front;
    int rear;
}Q1;

void queue_init()
{
    Q1.front=-1;
    Q1.rear=-1;
    for(int i = 0 ; i < SIZE ; i++)
    {
        Q1.arr[i]=-1;
    }
}
int queue_full()
{
    if( (Q1.rear+1) % SIZE == Q1.front)
    {
        return 1; //Queue is full
    }
    else
    {
        return 0;//Queue is NOt  full
    }
}
//--------------------------------------------------------
int queue_empty()
{
    if(Q1.front == -1)
    {
        return 1;//Queue is empty
    }
    else
    {
        return 0;////Queue is Not empty
    }
}
//----------------------------------------------------------------

void enque(int data)
{
    if(Q1.front == -1 && Q1.rear== -1) 
    {
       Q1.front =  Q1.rear = 0;
       Q1.arr[Q1.rear] = data;
    }
    else
    {
        Q1.rear = (Q1.rear+1)% SIZE;
        Q1.arr[Q1.rear] = data;
    }
}
//--------------------------------------------------------

void deque()
{
    int del = Q1.arr[Q1.front];
    printf("%d deleted\n",del);
    Q1.arr[Q1.front]=-1;
    if(  Q1.front == Q1.rear )
    {
        queue_init();
    }
    else{
        Q1.front= (Q1.front+1) % SIZE;
    }
}
//----------------------------------------------
void display_queue()
{
    printf("Queue Data : \n");
    for(int i = 0 ; i < SIZE ; i++)
    {
        printf("%d -> ",Q1.arr[i]);
    }
    printf("\n");
}




//-------------------------------------------------------------------
int main()
{
    queue_init();
    int ch;
    do
    { 
        printf("0.Exit\n1.Enque\n2.Deque\n3.Display\n");
        printf("Enter Ch : ");
        scanf("%d",&ch);
        switch (ch)
        {
            case 0:printf("Exit...\n");
                break;
            case 1:if( queue_full())
                    {
                        printf("Queue is already full..\n");
                    }
                    else{
                        int data;
                        printf("Enter the data : ");
                        scanf("%d",&data);
                        enque(data);
                    }
                    break;
            case 2:if(queue_empty())
                    {
                        printf("Queue is Empty..\n");
                    }
                    else
                    {
                        deque();
                    }
                    break;
            case 3: if(queue_empty())
                    {
                        printf("Queue is Empty..\n");
                    }
                    else{
                        display_queue();
                    }
                    break;
            default:printf("Inavlid Choice...\n");
                break;
        }
        
    } while (ch != 0);
    


    return 0;
}










