
class Node {
    int data;
    int priority;
    Node next;

    Node(int data, int priority) {
        this.data = data;
        this.priority = priority;
        this.next = null;
    }
}

public class Q_177_PriorityQueue {
    private Node head;

    public void enQueue(int data, int priority) {
        Node newNode = new Node(data, priority);

        if (head == null || priority > head.priority) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null && current.next.priority >= priority) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    public int deQueue() {
        if (isEmpty()) {
            System.out.println("Priority Queue Underflow");
            return -1;
        }
        int item = head.data;
        head = head.next;
        return item;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Priority Queue is Empty");
            return -1;
        }
        return head.data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.println("Value: " + current.data + " | Priority: " + current.priority);
            current = current.next;
        }
    }

    public static void main(String[] args) {
        Q_177_PriorityQueue pQ = new Q_177_PriorityQueue();

        pQ.enQueue(10, 2);
        pQ.enQueue(30, 4);
        pQ.enQueue(20, 3);
        pQ.enQueue(40, 5);

        System.out.println("Peek: " + pQ.peek());      // 40
        System.out.println("DeQueue: " + pQ.deQueue()); // 40
        System.out.println("Peek after deQueue: " + pQ.peek()); // 30
        System.out.println("Priority Queue:");
        pQ.display();
    }
}
