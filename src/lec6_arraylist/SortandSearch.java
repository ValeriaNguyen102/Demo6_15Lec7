package lec6_arraylist;

import java.util.Scanner;

public class SortandSearch {
    public static void main(String args[]) {
    Scanner scanner = new Scanner(System.in);
    int[] arr = new int[5];
    System.out.print("Enter 5 int: ");
    for(int i=0;i<arr.length;i++) {
            System.out.print("Arr[" + (i+1) + "] = ");
            arr[i]=scanner.nextInt(); 
    }
    //sap xep tang dan
     for (int i=0;i<arr.length-1;i++) {
            for (int j=i+1;j<arr.length;j++) {
                if (arr[i]>arr[j]) {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    System.out.print("Sorted array: ");
    for (int i=0;i<arr.length;i++) {
        System.out.print(arr[i] + " ");
    }
    System.out.println();
    
    System.out.print("Enter the number to find: ");
    int number = scanner.nextInt();
     
    }
}
//chua tim