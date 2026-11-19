package DataStructure;

public class Queue {
    private int front;
    private int rear;
    private final int size;
    int [] arr;
    Queue(int size){
        arr=new int[size];
        this.front=0;
        this.rear=-1;
        this.size=size;
    }

    public void enqueue(int data) {
        if (rear == size-1){
            System.out.println("Queue is full..");
            return;
        }
        rear++;
        arr[rear]=data;
    }
    public int dequeue() {
        if (front>rear){
            System.out.println("Queue is empty");
            return -1;
        }
        int value=arr[front];
        front++;
        return value;
    }

    void show(){
        for (int i=front; i<size; i++){
            System.out.print(arr[i]+"\t");
        }
    }
}
