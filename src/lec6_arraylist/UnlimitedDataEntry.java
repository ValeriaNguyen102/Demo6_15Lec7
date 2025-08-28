package lec6_arraylist;

import java.util.*;
import java.util.Scanner;

public class UnlimitedDataEntry {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> intnumber = new ArrayList<>();
        int sum = 0;
        int number = 0;
        while (number != -1) {
            sum += number;
            System.out.print("Enter a number (-1 tp quit): ");
            number = scanner.nextInt();
            intnumber.add(number);
        }
        System.out.println("Numbers entered: " + intnumber + ",The sum is: " + sum);
    }
}
