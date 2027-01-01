class Sort {
    public static int[] selection(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int min = arr[i];
            int loc = i;                                  
            for (int j = i + 1; j < arr.length; j++) {    
                if (min > arr[j]) {
                    min = arr[j];
                    loc = j;
                }
            }
            if (loc != i) {
                arr[loc] = arr[i];
                arr[i] = min;
            }
        }
        return arr;
    }

    public static void display(int[] arr) {
        for (int a : arr) {
            System.out.print("[ " + a + " ] ");
        }
        System.out.println();
    }
}