package lec6_arraylist;
import java.util.*;
import java.util.Scanner;
public class FindtheMaximumandMinimumValue {
    public static void main (String[] args) {
        Scanner scanner = new Scanner( System.in);
        System.out.print("Enter n:  ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        
        for (int i=0;i<n;i++) {
            System.out.print("Arr[" + (i+1) + "]: ");
            arr[i] = scanner.nextInt();
        }
        
        int minN=arr[0];
        int maxN=arr[0];
        
        for (int i=1;i<n;i++) {
            if (arr[i]>maxN) {
                maxN = arr[i];
            } else {
                minN = arr[i];
            }
        }
        System.out.println("The maximum value is: " + maxN);
        System.out.println("The minimum value is: " + minN);
    }
}
