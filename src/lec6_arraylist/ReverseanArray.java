package lec6_arraylist;
import java.util.*;
import java.util.Scanner;
public class ReverseanArray {
    public static void main (String args[]) {
        Scanner scanner = new Scanner (System.in);
        
        System.out.print("Enter n int: ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        
        for(int i=0;i<n;i++) {
            System.out.print("Arr[" + (i+1) + "] = ");
            arr[i] = scanner.nextInt(); 
        }
       
        for (int i=0;i<n/2;i++) {
            int temp = arr[i];
            arr[i] = arr[n-1-i];
            arr[n-1-i] = temp;
        }
        
        System.out.println("Array after reverse: ");
        for (int i=0;i<n;i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
