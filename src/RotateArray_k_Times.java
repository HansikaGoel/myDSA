import java.util.Scanner;

public class RotateArray_k_Times{
    public static int[] reverseArray(int[] arr, int i, int j){
        while(i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        i++;
        j--;
        }

        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the value of K:");
        int K = sc.nextInt();
        K=K%n;
        secondMaxNumber.printArray(arr, n);
        reverseArray(arr, 0, n - K - 1 );
        reverseArray(arr, n - K, n - 1);
        reverseArray(arr, 0, n - 1);
        System.out.println("The answer after K rotate is:");
        secondMaxNumber.printArray(arr, n);
    }
}