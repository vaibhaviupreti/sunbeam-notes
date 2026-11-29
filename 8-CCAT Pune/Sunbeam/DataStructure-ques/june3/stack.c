#include <stdio.h>
#include <stdlib.h>

#define SIZE 5

struct Stack
{
    int arr[SIZE];
    int top;
}st;

// fn declaration_____________________________________________________________
void stack_init();
int push_stack(int data);
int display_stack();
void pop_stack();
int stack_underflow();
int stack_overflow();

// fn definitions_____________________________________________________________
void stack_init(){
    st.top=-1;
}

int push_stack(int data){
    // check stack overflow:
    if(stack_overflow()){
        printf("\nDelete one element to push a new element in stack..\n");
    }
    st.arr[++st.top]=data; //adds data to top+1 position
    printf("\n you entered.. %d at %d\n",st.arr[st.top],st.top);
    return st.top; 
}

void pop_stack(){
    if(stack_underflow()){
        printf("The stack is already empty");
    }else{
        --st.top;
        display_stack();
    }
}

int stack_overflow(){
    if (st.top==SIZE-1){
        // printf("stack overflow...\n");
        return 1;
    }else{
        return 0;
    }
}

int stack_underflow(){
    if (st.top==-1){
        printf("stack overflow...\n");
        return 1;
    }else{
        return 0;
    }
}

int peek_stack(){
    printf("\npeek operation value: %d",st.arr[st.top]);
    return st.arr[st.top];
}

int display_stack(){
    printf("arr top : %d\n",st.top);
    printf("arr data at top: %d\n",st.arr[st.top]); //use for loop
    // for (int i=0;i<=SIZE-1;i++){ //0 1 2 3 4
    //     printf("\narr element %d is %d",i,st.arr[i]);
    // }
    for (int i=0;i<=st.top;i++){ //0 
        printf("\narr element %d is %d",i,st.arr[i]);
    }
}

// void pop_stack(){}
int main(){
    stack_init();
    int ch;
    do{
        printf("\n1.exit\n2.push\n3.pop\n4.peek\n");
        printf("select an option\n");
        scanf("%d",&ch);
        switch (ch)
        {
        case 1:
            printf("exit\n");
            exit(0);
            break;        
        case 2:
            printf("Selected push operation\n");
            int data;
            printf("Enter data value: ");
            scanf("%d",&data);
            push_stack(data); //fn call to push data
            display_stack(); //display stack after push
            break;
        case 3: 
            printf("pop operation:\n");
            pop_stack();
            break;
        case 4:
            peek_stack();
            break;
        
        default:
            break;
        }
    }while(ch!=0);

    push_stack(10);
    display_stack();
    
    return 0;
}