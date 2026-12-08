import java.util.*;
public class msort {
    public static void mergediv(int arr[], int start, int end) {
        if (start < end) {
            int mid = (start + end) / 2;
            mergediv(arr, start, mid);
            mergediv(arr, mid + 1, end);
            merge(arr, start, mid, end);
        }
    }
    public static void merge(int arr[], int start, int mid, int end) {
        int leftlen = mid - start + 1;
        int rightlen = end - mid;
        int leftarray[] = new int[leftlen];
        int rightarray[] = new int[rightlen];
        for (int i = 0; i < leftlen; i++)
            leftarray[i] = arr[start + i];
        for (int i = 0; i < rightlen; i++)
            rightarray[i] = arr[mid + 1 + i];
        int i = 0, j = 0, k = start;
        while (i < leftlen && j < rightlen) {
            if (leftarray[i] <= rightarray[j]) {
                arr[k++] = leftarray[i++];
            } else {
                arr[k++] = rightarray[j++];
            }
        }
        while (i < leftlen)
            arr[k++] = leftarray[i++];
        while (j < rightlen)
            arr[k++] = rightarray[j++];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        mergediv(arr, 0, n - 1);
        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(arr));
    }
}