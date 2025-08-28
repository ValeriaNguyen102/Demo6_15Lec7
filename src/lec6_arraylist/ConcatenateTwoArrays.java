package lec6_arraylist;
import java.util.*;
import java.util.Scanner;
public class ConcatenateTwoArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n for array 1: ");
        int n1 = scanner.nextInt();
        int[] a1 = new int[n1];
        for (int i = 0; i < n1; i++) {
            System.out.print("Arr[" + (i + 1) + "]: ");
            a1[i] = scanner.nextInt();
        }
        System.out.print("Enter n for array 2: ");
        int n2 = scanner.nextInt();
        int[] a2 = new int[n2];
        for (int i = 0; i < n2; i++) {
            System.out.print("Arr[" + (i + 1) + "]: ");
            a2[i] = scanner.nextInt();
        }
        int[] newArray = new int[n1 + n2];
        for (int i = 0; i < newArray.length; i++) {
            if (i < n1) {
                newArray[i] = a1[i];
            } else {
                newArray[i] = a2[i - n1];
            }
        }
        System.out.println("New array: " + Arrays.toString(newArray));
    }
}
