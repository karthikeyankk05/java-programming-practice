import java.util.*;
class stack
{
        int top;
        int [] stack;
        stack(int size)
        {
            stack = new int[size];
            top=-1;
        }
        void push(int n)
        {
            if(top== stack.length-1)
            {
                System.out.println("Stack Overflow");
            }
            else
            {
                stack[++top]=n;
            }
        }
        void pop()
        {
            if(top == -1)
            {
                System.out.println("Stack Underflow");
            }
            else
            {
                top--;
            }
        }
         void peek()
        {
            if(top == -1)
            {
                System.out.println("Stack is empty");
            }
            else
            {
                System.out.println(stack[top]);
            }
        }

        void display()
        {
            while(top!=-1)
            {
                System.out.println(stack[top]);
                top--;
            }
    }
    public static void main(String[] args)
    {
        int n = 5;
        stack ob = new stack(n);
        ob.push(10);
        ob.push(15);
        ob.push(20);
        ob.push(25);
        ob.pop();
        ob.peek();
        System.out.println("Elements in stack:");
        ob.display();
    }
}