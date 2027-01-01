class Stack {
    public static void main(String[] args) {
        int[] stack = new int[5];
        int top = -1;
        stack[++top] = 10;
        stack[++top] = 20;
        stack[++top] = 30;
        System.out.println("Peek: " + stack[top]);
        System.out.println("Pop: " + stack[top--]);
        System.out.println("Pop: " + stack[top--]);
        System.out.println("Peek: " + stack[top]);
    }
}