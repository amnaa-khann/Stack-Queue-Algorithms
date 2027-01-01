class Search {
    //Iterative 
    static int linearIterative(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                System.out.println("Target Found at Index: " + i);
                return i;
            }
        }
        System.out.println("Target Not Found");
        return -1;
    }
    //Recursive
    static int linearRecursive(int[] a, int target, int index) {
        if (index == a.length) {
            return -1;
        }
        return linearRecursive(a, target, index + 1);
    }
}