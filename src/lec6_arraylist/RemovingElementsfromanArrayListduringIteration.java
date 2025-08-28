package lec6_arraylist;
import java.util.*;
import java.util.Scanner;
public class RemovingElementsfromanArrayListduringIteration {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            list.add(scanner.nextInt());
        } 
        ArrayList<Integer> newList = new ArrayList<>();
        for (int num : list) {
            if (num <= 50) {
            newList.add(num);
            }
        }
        System.out.println("ArrayList after removing elements > 50: " + newList);
    }
}

