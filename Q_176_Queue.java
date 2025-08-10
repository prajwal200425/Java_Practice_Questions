
public class Q_176_Queue {
    private int[] Queue;
    private int front, rear, size, capacity;

    public Q_176_Queue(int capacity) {
        this.capacity = capacity;
        Queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enQueue(int item) {
        if (isFull()) {
            System.out.println("Queue Overflow");
            return;
        }
        rear = (rear + 1) % capacity;
        Queue[rear] = item;
        size++;
    }

    public int deQueue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return -1;
        }
        int item = Queue[front];
        front = (front + 1) % capacity;
        size--;
        return item;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return Queue[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int getSize() {
        return size;
    }

    public static void main(String[] args) {
        Q_176_Queue Q = new Q_176_Queue(5);

        Q.enQueue(10);
        Q.enQueue(20);
        Q.enQueue(30);
        Q.enQueue(40);
        Q.enQueue(50);

        System.out.println("Front: " + Q.peek()); // Output: 10
        System.out.println("DeQueue: " + Q.deQueue()); // Output: 10
        System.out.println("Front after deQueue: " + Q.peek()); // Output: 20
        System.out.println("Is Queue full? " + Q.isFull()); // Output: true
        System.out.println("Is Queue empty? " + Q.isEmpty()); // Output: false
    }
}
