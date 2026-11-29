package com.sunbeam.utils;

import com.sunbeam.Employee;

public class GrowableStack implements Stack {
	private Employee[] stack;
    private int top;

    public GrowableStack() {
        stack = new Employee[STACK_SIZE];
        top = -1;
    }

    @Override
    public void push(Employee e) {
        if (top == stack.length - 1) {
            
            Employee[] newStack = new Employee[stack.length * 2];
            System.arraycopy(stack, 0, newStack, 0, stack.length);
            stack = newStack;
        }
        stack[++top] = e;
        System.out.println("Pushed: " + e);
    }

    @Override
    public Employee pop() {
        if (top >= 0) {
            return stack[top--];
        }
        System.out.println("Stack Underflow! Nothing to pop.");
        return null;
    }


}
