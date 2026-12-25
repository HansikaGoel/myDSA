import java.util.Scanner;
public class ReverseArray {
    public static void main(String[] args){Scanner sc= new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        System.out.println("Enter the elements of the array:");
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Original Array:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
        //reverse array
        int temp=0;                          //int i=0; int j=n-1;
        for(int i=0;i<n/2;i++){              //while(i<=j){
            temp=arr[i];                     //temp=arr[i];
            arr[i]=arr[n-1-i];               //arr[i]=arr[n-1-i];
            arr[n-1-i]=temp;                 //arr[n-1-i]=temp;
        }                                    //}
        System.out.println("\nReversed Array:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
    }
}
