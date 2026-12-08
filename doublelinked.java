import java.util.*;
class Node
{
    int data;
    Node next;
    Node prev;
    Node(int d)
    {
        data = d;
        next = null;
        prev=null;
    }
}
class doublelinkedlist
{
    Node head , tail;
    void insertend(int d)
    {
        Node n = new Node(d);
        if(head == null)
            {
                head = tail = n;
            }
        else
        {
            n.prev = tail;
            tail.next = n;
            tail = n;
        }
       // System.out.println("Head: " +head);
        //System.out.println("Tail: " +tail);
    }
    void insertbegin(int e)
    {
        Node n = new Node(e);
            n.next = head;
            head.prev = n;
            head = n;
    }
    void insertpos(int pos , int f)
    {
        if(pos==1) insertbegin(f);
        else{
        Node n = new Node(f);
        Node t = head;
        for(int i=1;i<pos-1;i++){
            t=t.next;
        }
        n.next = t.next;
        t.prev = n;
        n.prev = t;
        t.next = n;}
    }
    void deletepos(int pos)
    {
        Node t = head;
        for(int i=1;i<pos-1;i++){
            t=t.next;
        }
        t.next.next.prev=t;
        t.next=t.next.next;
        

    }
    void deletebegin()
    {
        head = head.next;
        head.prev = null;
    }
    void deletelast()
    {
        Node t = head;
        while(t.next!=tail)
        {
            t=t.next;
        }
        tail.prev = null;
        t.next = null;
        tail = t;
    }
    void search(int tar){
        Boolean isfound = false;
        Node t = head;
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
        Node temp = head;
        while(temp!= null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    void reverse(){
        Node temp = tail;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.prev;
        }
    }
}
class doublelinked
{
    public static void main(String[] args)
    {
        
        doublelinkedlist s = new doublelinkedlist();
        s.insertend(15);
        s.insertend(25);
        s.insertend(30);
        s.insertbegin(45);
        s.insertend(99);
        s.insertend(845);
        s.insertbegin(10);
        s.display();
        System.out.println();
        s.reverse();
       /*  s.deletebegin();
        s.search(500);
        s.insertpos(2,34);
        s.deletepos(3);
        s.display();*/
    }
}