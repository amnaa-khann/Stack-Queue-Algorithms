class Node {
    int data;
    Node Next;
    public Node(int a) {
        this.data = a;
        this.Next = null;
    }
}
class LinkedStack {
    private Node top;
    public LinkedStack() {
        top = null;
    }
    public boolean isEmpty() {
        return top == null;
    }
    public int push(int value) {
        Node newNode = new Node(value);
        newNode.Next = top;
        top = newNode;
        return value;
    }
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int value = top.data;
        top = top.Next;
        return value;
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return;
        }
        System.out.println("Top");
        for (Node current = top; current != null; current = current.Next) {
            System.out.println(current.data);
        }
        System.out.println("Bottom");
    }
}