public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {10, 25, 30, 15, 40, 50};
        int key = 30;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Key " + key + " found at position " + (i + 1));
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("Key " + key + " not found in the array.");
    }
}
