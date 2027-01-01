class ArrayStack {
    private int[] stack;
    private int top;

    public ArrayStack(int size) {
        stack = new int[size];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == stack.length - 1;
    }

    public int push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return -1;
        }
        top++;
        stack[top] = value;
        return value;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int value = stack[top];
        top--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return stack[top];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return;
        }
        System.out.println("Top");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
        System.out.println("Bottom");
    }

    public int findMax() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int max = stack[0];
        for (int i = 1; i <= top; i++) {
            if (stack[i] > max) {
                max = stack[i];
            }
        }
        return max;
    }

    public int findMin() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int min = stack[0];
        for (int i = 1; i <= top; i++) {
            if (stack[i] < min) {
                min = stack[i];
            }
        }
        return min;
    }

    //search and average
}