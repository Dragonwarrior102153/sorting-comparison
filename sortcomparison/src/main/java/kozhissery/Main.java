package kozhissery;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand;
        int len;
        String arrType;
        try (Scanner scanner = new Scanner(System.in)) {
            rand = new Random();
            System.out.print("Type of array: ");
            arrType = scanner.nextLine();

            System.out.print("Size of random arr: ");
            len = scanner.nextInt();
        }

        int[] arr = new int[len];

        switch (arrType) {
            case ("Random") -> {
                for (int x = 0; x < len; x++) {
                    arr[x] = rand.nextInt(10000);
                }
            }

            case ("Ascending") -> {
                for (int x = 0; x < len; x++) {
                    arr[x] = x;
                }
            }

            case ("Descending") -> {
                for (int x = 0; x < len; x++) {
                    arr[x] = len - x;
                }
            }
        }

        System.out.println("Insertion Sort:");
        System.out.println("Best Case O(n): " + len);
        System.out.println("Average Case O(n^2): " + len * len);
        System.out.println("Worst Case O(n^2): " + len * len);
        InsertionSort toSort = new InsertionSort(arr.clone());
        System.out.println(toSort.sort());

        System.out.println("\nSelection Sort:");
        System.out.println("Best Case O(n^2): " + len * len);
        System.out.println("Average Case O(n^2): " + len * len);
        System.out.println("Worst Case O(n^2): " + len * len);
        SelectionSort toSort2 = new SelectionSort(arr.clone());
        System.out.println(toSort2.sort());

        System.out.println("\nQuick Sort:");
        System.out.println("Best Case O(nlog(n)): " + len * Math.log(len));
        System.out.println("Average Case O(nlog(n)): " + len * Math.log(len));
        System.out.println("Worst Case O(n^2): " + len * len);
        QuickSort toSort3 = new QuickSort(arr.clone());
        System.out.println(toSort3.sort());

        double nFactorial = 1;
        for (int i = 1; i <= len; i++) {
            nFactorial = nFactorial * i;
        }
        System.out.println(nFactorial);

        System.out.println("\nMonkey Sort:");
        System.out.println("Best Case O(n): " + len);
        System.out.println("Average Case O(n n!): " + String.format("%.3e", len * nFactorial));
        System.out.println("Worst Case O(infinity): infinity");
        MonkeySort toSort4 = new MonkeySort(arr.clone());
        System.out.println(toSort4.sort());
    }
}