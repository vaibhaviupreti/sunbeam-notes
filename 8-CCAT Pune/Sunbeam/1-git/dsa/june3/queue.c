#include <stdio.h>

#define SIZE 5

struct queue
{
   int arr [SIZE];
   int front;
   int rear;
}Q1;
// function def____________________________________________________________
void init_queue ();
int queue_full();
int queue_empty();
void enque(int data);
void dequeue(int data);
void display_queue();

// function def____________________________________________________________
void init_queue (){
    Q1.front=-1;
    Q1.rear=-1;
}

int queue_full(){
    if(Q1.rear==SIZE-1){
        return 1; //queue is full
    }else{
        printf("queue is not full");
    }
}

int queue_empty(){
    if(Q1.front==-1||Q1.rear<Q1.front){
        return 1; //is empty
    }else{
        return 0; //not empty
    }
}

void enque(int data){
    if(Q1.front==-1&&Q1.rear==-1){
        Q1.front=Q1.rear=0;
        Q1.arr[Q1.rear]=data;
    }else{
        // when there are some elements
        Q1.rear++;
        Q1.arr[Q1.rear]=data;
    }
}

void dequeue(int data){
    int del=Q1.arr[Q1.front];
    printf("%d is deleted.\n",del);
    Q1.arr[Q1.front]=-1;
    Q1.front++;
}

void display_queue(){
    printf("queue data: \n");
    for (int i=Q1.front;i<=Q1.rear;i++){
        printf("%d->",Q1.arr[i]);
    }
    printf("\n");
}
// ___________________________________main________________________________
int main(){
        void init_queue();
        int ch;

        do{
        printf("0.Exit\n1.Enqueue\n2.dequeue\n3.Display queue\n");
        printf("Enter choice:\n");
        scanf("%d",&ch);
        switch (ch)
        {
        case 0:
            printf("Exit\n");
            break;

        case 1:if(queue_full()){
            printf("Queue is already full\n");
        }else{
            int data;
            printf("enter the data");
            scanf("%d",&data);
            enque(data);
        }
        break;

        case 2:if(queue_empty()){
            printf("queue is empty");
        }else{
            display_queue();
        }
        break;
        
        default:printf("invalid choice\n");
            break;
        }
    }while (ch!=0);
    
}