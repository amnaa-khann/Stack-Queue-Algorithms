class Stack {
    public static String reverse(String text) {
        char[] stack = new char[text.length()];
        int top = -1;
        for (int i = 0; i < text.length(); i++) {
            stack[++top] = text.charAt(i);
        }
        String result = "";
        while (top >= 0) {
            result = result + stack[top--];
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("Data: " + reverse("Data"));
        System.out.println("Amna Khan: " + reverse("Amna Khan"));
    }
}