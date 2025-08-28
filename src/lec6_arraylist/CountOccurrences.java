package lec6_arraylist;
import java.util.*;
import java.util.Scanner;
public class CountOccurrences {
    public static void main (String args[]) {
        Scanner scanner = new Scanner (System.in);
        
        System.out.print("Enter n int: ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        
        for(int i=0;i<n;i++) {
            System.out.print("Arr[" + (i+1) + "] = ");
            arr[i] = scanner.nextInt(); 
        }
        
        System.out.print("Enter number to find X = ");
        int x = scanner.nextInt();
        
        int count=0;
        for (int i=0;i<n;i++) {
            if (arr[i]==x) {
                
                        
                count++;
            } 
        }
        System.out.println("The number " + x + " appears " + count + " times. ");
    }
}
