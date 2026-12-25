import java.util.Scanner;

public class secondMaxNumber {
    public static void printArray(int[] arr, int n){
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n= sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter the elements of array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        printArray(arr,n);
        int max=Integer.MIN_VALUE, secmax=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(max<arr[i]) {
                secmax=max;
                max = arr[i];
            }
            if(secmax<arr[i] && arr[i]!=max) {
                    secmax = arr[i];
            }
        }
        System.out.println(secmax);
    }
}
