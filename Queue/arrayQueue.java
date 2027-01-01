class ArrayQueue {
    private int[] queue;
    private int front, rear;
    public ArrayQueue(int size) {
        queue = new int[size];
        front = 0;
        rear = -1;
    }
    public boolean isFull() {
        return rear == queue.length - 1;
    }
    public boolean isEmpty() {
        return rear == -1;
    }
    public int size() {
        return rear - front + 1;
    }
    public int enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue Overflow");
            return -1;
        }
        queue[++rear] = value;
        return value;
    }
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        int value = queue[front];
        if (front == rear) {    
            front = 0;
            rear = -1;
        } else {
            front++;
        }
        return value;
    }
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return queue[front];
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        System.out.println("Front");
        for (int i = front; i <= rear; i++) {
            System.out.println(queue[i]);
        }
        System.out.println("Rear");
    }
    public int search(int value) {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        for (int i = front; i <= rear; i++) {
            if (queue[i] == value) {
                return i - front + 1;    
            }
        }
        return -1;    
    }
}