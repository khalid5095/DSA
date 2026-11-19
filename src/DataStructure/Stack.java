package DataStructure;

public class Stack {
//    // stach using array
//    int [] arr=new int[6];
//    int top;
//    int size;
//    Stack(){
//        size=arr.length;
//        top=-1;
//    }
//    public void push(int data){
//        if (top<size){
//            arr[++top]=data;
//        }else {
//            System.out.println("Stack overflow..");
//        }
//    }
//    public int pop() {
//        if (top==-1){
//            System.out.println("Stack Underflow");
//            return -1;
//        }
//        int value=arr[top];
//        arr[top]=0;
//        top--;
//        return value;
//    }
//    int peek(){
//        return arr[top];
//    }
//    void printStack(){
//        for (int i : arr){
//            System.out.print(i+"\t");
//        }
//        System.out.println();
//    }
    Node top;
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
        void push(int data){
            Node newNode=new Node(data);
            newNode.next=top;
            top=newNode;
        }
        int pop(){
           if (top==null){
               System.out.println("Underflow");
               return -1;
           }
           int value=top.data;
           top=top.next;
           return value;
        }
        void printStack(){
        Node current=top;
        while (current != null){
            System.out.print(current.data+"\t");
            current=current.next;
        }
        }
    }

