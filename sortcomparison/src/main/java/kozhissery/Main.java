package kozhissery;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand;
        int len;
        String arrType;
        SortingDetails sorted6 = null;
        try (Scanner scanner = new Scanner(System.in)) {
            rand = new Random();
            System.out.print("Type of array (Random, Ascending, or Descending): ");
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
        SortingDetails sorted = toSort.sort();
        System.out.println(sorted);

        System.out.println("\nSelection Sort:");
        System.out.println("Best Case O(n^2): " + len * len);
        System.out.println("Average Case O(n^2): " + len * len);
        System.out.println("Worst Case O(n^2): " + len * len);
        SelectionSort toSort2 = new SelectionSort(arr.clone());
        SortingDetails sorted2 = toSort2.sort();
        System.out.println(sorted2);

        System.out.println("\nQuick Sort:");
        System.out.println("Best Case O(nlog(n)): " + len * Math.log(len));
        System.out.println("Average Case O(nlog(n)): " + len * Math.log(len));
        System.out.println("Worst Case O(n^2): " + len * len);
        QuickSort toSort3 = new QuickSort(arr.clone());
        SortingDetails sorted3 = toSort3.sort();
        System.out.println(sorted3);

        System.out.println("\nMerge Sort:");
        System.out.println("Best Case O(nlog(n)): " + len * Math.log(len));
        System.out.println("Average Case O(nlog(n)): " + len * Math.log(len));
        System.out.println("Worst Case O(nlog(n)): " + len * Math.log(len));
        MergeSort toSort4 = new MergeSort(arr.clone());
        SortingDetails sorted4 = toSort4.sort();
        System.out.println(sorted4);

        System.out.println("\nBubble Sort:");
        System.out.println("Best Case O(n^2): " + len * len);
        System.out.println("Average Case O(n^2): " + len * len);
        System.out.println("Worst Case O(n^2): " + len * len);
        BubbleSort toSort5 = new BubbleSort(arr.clone());
        SortingDetails sorted5 = toSort5.sort();
        System.out.println(sorted5);

        double nFactorial = 1;
        for (int i = 1; i <= len; i++) {
            nFactorial = nFactorial * i;
        }

        System.out.println("\nMonkey Sort:");
        System.out.println("Best Case O(n): " + len);
        System.out.println("Average Case O(n n!): " + String.format("%.3e", len * nFactorial));
        System.out.println("Worst Case O(infinity): infinity");
        MonkeySort toSort6 = new MonkeySort(arr.clone());
        if (len < 12) {
            sorted6 = toSort6.sort();
            System.out.println(sorted6);
        } else {
            System.out.println("Array too big for monkey sort");
        }
        System.out.println("\nSummary Report (time is in milliseconds)");
        System.out.println("-----------------------------");
        System.out.printf("\nInsertion Sort: " + "%11.5f", sorted.time() / 1000000);
        System.out.printf("\nSelection Sort: " + "%11.5f", sorted2.time() / 1000000);
        System.out.printf("\nBubble Sort: " + "%14.5f", sorted5.time() / 1000000);
        System.out.printf("\nQuick Sort: " + "%15.5f", sorted3.time() / 1000000);
        System.out.printf("\nMerge Sort: " + "%15.5f", sorted4.time() / 1000000);
        if (len < 12 && sorted6 != null) {
            System.out.printf("\nMonkey Sort: " + "%14.5f", sorted6.time() / 1000000);
        }
    }
}