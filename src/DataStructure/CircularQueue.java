package DataStructure;

public class CircularQueue {
    int [] arr;
    int front;
    int rear;
    int count;
    int size;
    CircularQueue(int size){
        arr=new int[size];
        this.size=size;
        front=0;
        rear=-1;
        count=0;
    }
    // enqueue
    void enqueue(int data){
        if (count==size){
            System.out.println("Queue is full");
            return;
        }
        rear=(rear+1)%size;
        arr[rear]=data;
        count++;
        System.out.println(data+" Inserted");
    }
    //dequeue
    int dequeue(){
        if (count==0){
            System.out.println("Queue is Empty");
            return -1;
        }
        int value=arr[front];
        front=(front+1)%size;
        count--;
        return value;
    }
    //show
    void show(){
        int index = front;

        for (int i = 0; i < count; i++) {
            System.out.print(arr[index] + "\t");
            index = (index + 1) % size;
        }

    }

    public static void main(String[] args) {
        CircularQueue cq=new CircularQueue(5);
        cq.enqueue(50);
        cq.enqueue(90);
        cq.enqueue(67);
        cq.enqueue(55);
        cq.enqueue(24);
        System.out.println(cq.dequeue());
        cq.enqueue(80);
        cq.show();
    }
}
