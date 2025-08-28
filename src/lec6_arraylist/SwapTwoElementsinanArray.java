package lec6_arraylist;

import java.util.Scanner;

public class SwapTwoElementsinanArray {
    public static void main (String[] args) {
        Scanner scanner = new Scanner( System.in);
        System.out.print("Enter n:  ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        
        for (int i=0;i<n;i++) {
            System.out.print("Arr[" + (i+1) + "]: ");
            arr[i] = scanner.nextInt();
        }
        System.out.print("Enter index1 to swap: ");
        int index1=scanner.nextInt();
        System.out.print("Enter index2 to swap: ");
        int index2=scanner.nextInt();

        if(index1>=0&&index1<n&&index2>=0&&index2<n) {
            int temp=arr[index1];
            arr[index1]=arr[index2];
            arr[index2]=temp;
        }
        System.out.print("Array after swap: ");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
