#include <stdio.h>
#define SIZE 5

//------------------------------------------------------
typedef struct queue {
    int arr[SIZE];
    int front;
    int rear;
} Queue;

//--------------------------------------------------------
void init_queue(Queue *qp) {
    qp->front = -1;
    qp->rear = -1;
    for (int i = 0; i < SIZE; i++)
        qp->arr[i] = -1;
}

//--------------------------------------------------------
int check_full(Queue *q1) {
    if ((q1->rear + 1) % SIZE == q1->front)
        return 1; // Queue is full
    else
        return 0;
}

//--------------------------------------------------------
int check_empty(Queue *qp) {
    return (qp->front == -1);
}

//--------------------------------------------------------
void Enque(Queue *qp, int data) {
    

    if (check_empty(qp)) 
    {
        qp->front = qp->rear = 0;
    } 
    else 
    {
        qp->rear = (qp->rear + 1) % SIZE;
    }

    qp->arr[qp->rear] = data;
}

//--------------------------------------------------------
void Deque(Queue *qp) 
{
    
    int deleted = qp->arr[qp->front];
    printf("%d Deleted\n", deleted);
    qp->arr[qp->front] = -1;

    if (qp->front == qp->rear) 
    {
        qp->front = qp->rear = -1; // Queue becomes empty
    } 
    else 
    {
        qp->front = (qp->front + 1) % SIZE;
    }
}

//--------------------------------------------------------
void display_queue(Queue *qp) 
{
    printf("Queue: ");
    int i = qp->front;
    while (1) 
    {
        printf("%d -> ", qp->arr[i]);
        if (i == qp->rear)
            break;
        i = (i + 1) % SIZE;
    }
    printf("\nFront = %d  Rear = %d\n", qp->front, qp->rear);
}

//--------------------------------------------------------
int main() {
    Queue q1;
    init_queue(&q1);

    int data, ch;
    do {
        printf("\n0.Exit\n1.Enqueue\n2.Dequeue\n3.Display Queue\n");
        printf("Enter Choice : ");
        scanf("%d", &ch);

        switch (ch) {
            case 0:
                printf("````Exit`````\n");
                break;

            case 1:
                if (check_full(&q1)) 
                {
                    printf("Queue is FULL\n");
                }
                else 
                {
                    printf("Enter Data: ");
                    scanf("%d", &data);
                    Enque(&q1, data);
                }
                break;

            case 2:
                if (check_empty(&q1)) 
                {
                    printf("Queue is EMPTY\n");
                }
                else
                {
                    Deque(&q1);
                    printf("Dequeued element\n");   
                }
                break;

            case 3:
                if (check_empty(&q1)) 
                {
                    printf("Queue is EMPTY\n");
                }
                else
                {
                     display_queue(&q1);
                }
                break;
            default:
                printf("Invalid Choice..\n");
        }

    } while (ch != 0);

    return 0;
}
