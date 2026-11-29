package kozhissery;

import java.util.Random;

public class MonkeySort extends Sort {
    public MonkeySort() {
        super();
    }

    public MonkeySort(int[] unsortedArr) {
        super(unsortedArr);
    }

    private boolean sorted(int[] arr) {
        int len = arr.length;
        boolean sorted = true;
        for (int x = 0; x < len - 1; x++) {
            if (arr[x] > arr[x + 1]) {
                sorted = false;
            }
        }
        return sorted;
    }

    private void randomize(int[] arr, Random rand) {
        int len = arr.length - 1;
        for (int x = len; x > 0; x--) {
            int randIndex = rand.nextInt(x + 1);
            int temp = arr[randIndex];
            arr[randIndex] = arr[x];
            arr[x] = temp;
        }
    }

    @Override
    public SortingDetails sort() {
        if (this.unsortedArr.length <= 11) {
            long startTime = System.nanoTime();
            boolean isSorted = sorted(this.unsortedArr);
            Random rand = new Random();
            while (isSorted == false) {
                randomize(this.unsortedArr, rand);
                isSorted = sorted(this.unsortedArr);
            }
            long endTime = System.nanoTime();

            int[] sortedArray = this.unsortedArr;

            return new SortingDetails(sortedArray, endTime - startTime);
        } else {
            throw new IllegalArgumentException("Array is too long to risk monkey sort. 11 values max.");
        }
    }
}
