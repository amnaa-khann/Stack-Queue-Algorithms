class circularQueue {
    private int[] queue;
    private int front, rear;

    public circularQueue(int size) {
        queue = new int[size];
        front = 0;
        rear = -1;
    }
}