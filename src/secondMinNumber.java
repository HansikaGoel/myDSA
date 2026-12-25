import java.util.Scanner;
public class secondMinNumber {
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
        int min=Integer.MAX_VALUE, secmin=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(min>arr[i]) {
                secmin=min;
                min = arr[i];
            }
            if(secmin >arr[i] && arr[i]!=min){
                    secmin = arr[i];
            }
        }
        System.out.println(secmin);
    }
}
