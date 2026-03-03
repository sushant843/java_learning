public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {9, 5, 1, 4, 31,12,3,5};
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        System.out.println("Array after Insertion Sort:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
      } }}
