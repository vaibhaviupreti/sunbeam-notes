#include<stdio.h>

#define SIZE 5

struct stack
{
    int arr[SIZE];
    int top;

}st;

void init_stack()
{
    st.top = -1;
}

int is_full()
{
    if(st.top == SIZE -1)
    {
        return 1; //stack is full / Overflow
    }
    else
    {
        return 0; //stack is not full
    }
}

int is_empty()
{
    if(st.top ==  -1)
    {
        return 1; //stack is empty / Ounderflow
    }
    else
    {
        return 0; //stack is not empty
    }
}

int is_peek()
{
    return st.arr[st.top];
}
void push(int data)
{
    st.arr[++st.top]=data;
    printf("Data Added %d \n",data);
}
void pop ()
{
    int del  = st.arr[st.top];
    printf("%d Deleted..\n",del);
    st.top--;

}
int peek()
{
    return st.arr[st.top];
}


int main()
{
    init_stack();
    int ch;
    do
    {
        printf("0.Exit\n1.Push\n2.Pop\n3.Peek");
        printf("Enter the choice : ");
        scanf("%d",&ch);
        switch (ch)
        {
        case 0:printf("Exit\n");
                break;
        case 1:if(is_full())
            {
                printf("Stack is overflow..\n");
            }
            else
            {
                int data;
                printf("Enter the data : ");
                scanf("%d",&data);
                push(data);

            }
            break;

        case 2 :if(is_empty())
            {
                printf("Stack is underflow..\n");
            }
            else
            {
                pop();
            }
            break;
        case 3:if(is_empty())
            {
                printf("Stack is underflow..\n");
            }
            else
            {
                int p = peek();
                printf("Top => %d \n",p);
            }
            break;
        default:printf("Invalid Choice..\n");
            break;
        }
    } while (ch != 0);
    
}


