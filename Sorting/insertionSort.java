class Sort {
    public static void display(int[] arr) {
        for (int a : arr) {
            System.out.print("[ " + a + " ]");
        }
        System.out.println();
    }
    public static int[] insertion(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int value = arr[i];
            int j = i - 1;
            while (j >= 0 && value < arr[j]) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = value;
        }
        return arr;
    }
}