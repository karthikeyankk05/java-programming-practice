class node
{
    int data;
    node next;
    node(int d)
    {
        data =d;
        next = null;
    }
}
class stack
{
    node top =null;
    void push(int d)
    {
        node n = new node(d);
        n.next=top;
        top=n;
    }

    void pop()
    {
        if (top!=null) 
        {
            top = top.next;   
        }
        else
        {
            System.out.print("Underflow");
        }
    }

    void peek()
    {
        System.out.println(top.data);
    }

    void display()
    {
        node temp = top;
        System.out.println("The elements are: ");
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
class linkedstack
{
    public static void main(String[] args)
    {
        stack s = new stack();
        s.push(20);
        s.push(25);
        s.push(30);
        s.push(35);
        s.push(40);
        s.display();
        s.pop();
        s.display();
        System.out.println("The top element is: ");
        s.peek();
    }

}