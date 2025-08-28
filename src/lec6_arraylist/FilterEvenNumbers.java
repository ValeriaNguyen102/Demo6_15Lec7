package lec6_arraylist;
import java.util.*;
import java.util.Scanner;
public class FilterEvenNumbers {
     public static void main (String args[]) {
        Scanner scanner = new Scanner (System.in);
        
        System.out.print("Enter n int: ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        
        for(int i=0;i<n;i++) {
            System.out.print("Arr[" + (i+1) + "] = ");
            arr[i] = scanner.nextInt(); 
        }
        
        ArrayList<Integer> evenNumber = new ArrayList<>();
        for(int i=0;i<n;i++) {
            if (arr[i]%2==0) {
                evenNumber.add(arr[i]);
            }
        }
        System.out.println("List of even number: " + evenNumber);
    }
}
