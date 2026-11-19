package Array;

public class Node {
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class MyLinkList{
    Node head=null;
    void add(int data){
        Node newNode=new Node(data);
        if (head==null){
            head=newNode;
            return;
        }
        Node current=head;
        while (current.next != null){
            current=current.next;
        }
        current.next=newNode;
    }
    //add first
    void addFirst(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }
    //add Last
    void addLast(int data){
        Node newNode=new Node(data);
        //if empty
        if (head==null){
            head=newNode;
            return;
        }
       Node current=head;
        while (current.next != null){
            current=current.next;
        }
        current.next=newNode;
    }
    //delete
    void delete(int data){
        //if empty
        if (head==null){
            return;
        }
        if (head.data==data){
            head=head.next;
            return;
        }
        Node current=head;
        while (current.next != null && current.next.data != data){
            current=current.next;
        }
       if (current.next != null){
           current.next=current.next.next;
       }
    }
    //display
    void display(){
        Node current=head;
        while (current != null){
            System.out.print(current.data+"\t");
            current=current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        MyLinkList l=new MyLinkList();
        l.add(10);
        l.add(20);
        l.addFirst(50);
        l.addLast(60);
//        l.delete(50);
//        l.delete(60);
//        l.delete(10);
//        l.delete(20);
        l.display();
    }
}