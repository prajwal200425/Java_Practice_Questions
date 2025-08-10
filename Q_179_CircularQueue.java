
public class Q_179_CircularQueue {
    private int[] Queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public Q_179_CircularQueue(int capacity) {
        this.capacity = capacity;
        Queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean enQueue(int item) {
        if (isFull()) {
            return false;
        }
        rear = (rear + 1) % capacity;
        Queue[rear] = item;
        size++;
        return true;
    }

    public Integer deQueue() {
        if (isEmpty()) {
            return null;
        }
        int item = Queue[front];
        front = (front + 1) % capacity;
        size--;
        return item;
    }

    public Integer peek() {
        if (isEmpty()) {
            return null;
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
        Q_179_CircularQueue cQ = new Q_179_CircularQueue(5);

        System.out.println(cQ.enQueue(10)); // true
        System.out.println(cQ.enQueue(20)); // true
        System.out.println(cQ.enQueue(30)); // true
        System.out.println(cQ.enQueue(40)); // true
        System.out.println(cQ.enQueue(50)); // true
        System.out.println(cQ.enQueue(60)); // false (full)

        System.out.println("Front item: " + cQ.peek()); // 10

        System.out.println(cQ.deQueue()); // 10
        System.out.println(cQ.deQueue()); // 20

        System.out.println(cQ.enQueue(60)); // true
        System.out.println(cQ.enQueue(70)); // true
        System.out.println(cQ.isFull());    // true
    }
}
