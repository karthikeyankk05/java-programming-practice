import java.util.*;
class node
{
    int data;
    node next;
    node(int d)
    {
        data = d;
        next = null;
    }
}
class singlelinkedlist
{
    node head , tail;
    void insertend(int d)
    {
        node n = new node(d);
        if(head == null)
            {
                head = tail = n;
            }
        else
        {
            tail.next = n;
            tail = n;
        }
    }
    void insertbegin(int e)
    {
        node n = new node(e);
            n.next = head;
            head = n;
    }
    void insertpos(int pos , int f)
    {
        if(pos==1) insertbegin(f);
        else{
        node n = new node(f);
        node t = head;
        for(int i=1;i<pos-1;i++){
            t=t.next;
        }
        n.next = t.next;
        t.next = n;}
    }
    void deletepos(int pos)
    {
        node t = head;
        for(int i=1;i<pos-1;i++){
            t=t.next;
        }
        t.next=t.next.next;

    }
    void deletebegin()
    {
        head = head.next;
    }
    void deletelast()
    {
        node t = head;
        while(t.next!=tail)
        {
            t=t.next;
        }
        t.next = null;
        tail = t;
    }
    void search(int tar){
        Boolean isfound = false;
        node t = head;
        while(t!=null){
            int x = t.data;
            if(x==tar){ 
                System.out.println("Found");
                isfound =true;
                break;
            }
            t=t.next;
        }
        if(!isfound) System.out.println("Not Found");
    }
    void display()
    {
        node temp = head;
        while(temp!= null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
class linkedlist
{
    public static void main(String[] args)
    {
        
        singlelinkedlist s = new singlelinkedlist();
        s.insertend(15);
        s.insertend(25);
        s.insertend(30);
        s.insertbegin(10);
        s.insertbegin(5);
        s.insertbegin(0);
        s.deletebegin();
        s.deletelast();
        s.insertpos(2,40);
        s.deletepos(3);
        s.search(25);
        s.search(30);
        s.display();
    }
}