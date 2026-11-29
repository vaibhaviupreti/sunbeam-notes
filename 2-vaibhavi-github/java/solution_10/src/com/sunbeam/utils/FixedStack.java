package com.sunbeam.utils;

import com.sunbeam.Employee;

public class FixedStack implements Stack {
	private Employee[] stack;
    private int top;

    public FixedStack() {
        stack = new Employee[STACK_SIZE];
        top = -1;
    }

    @Override
    public void push(Employee e) {
        if (top < STACK_SIZE - 1) {
            stack[++top] = e;
            System.out.println("Pushed: " + e);
        } else {
            System.out.println("Stack Overflow! Cannot push.");
        }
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
