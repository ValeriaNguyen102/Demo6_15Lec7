package lec6_arraylist;
import java.util.*;
import java.util.Scanner;
public class RemoveDuplicateElements {
    public static void main(String args[]) {
    Scanner scanner = new Scanner(System.in);
    //tao mang goc
    ArrayList<Integer> intnumber = new ArrayList<>();
    //nhap so luong
    System.out.print("Enter n int: ");
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
    //nhap tung arr[]
        for(int i=0;i<n;i++) {
            System.out.print("Arr[" + (i+1) + "] = ");
            intnumber.add(scanner.nextInt()); 
        }
        //tao mang luu 
        ArrayList<Integer>result= new ArrayList<>();
        
        //duyet
        for (int i=0;i<intnumber.size();i++) {
               int x = intnumber.get(i);
               boolean sotrung = false;
               
        //kiem tra co trong result chua
               for (int j =0;j<result.size();j++) {
                   if (x==result.get(j)) {
                       sotrung = true;
                       break;
                   }
               }
               if (sotrung == false) {
                   result.add(x);
               }
            }
            System.out.print("Array after removing duplicate numbers: ");
            for (int i=0;i<result.size();i++) {
                System.out.print(result.get(i) + " ");
        }
    }
}

