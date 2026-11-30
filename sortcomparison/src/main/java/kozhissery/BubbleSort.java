package kozhissery;

public class BubbleSort extends Sort {
    public BubbleSort() {
        super();
    }

    public BubbleSort(int[] unsortedArr) {
        super(unsortedArr);
    }

    @Override
    public SortingDetails sort() {
        long startTime = System.nanoTime();
        for (int i = 0; i < this.unsortedArr.length; i++) {
            for (int j = 0; j < this.unsortedArr.length - i - 1; j++) {
                if (this.unsortedArr[j] > this.unsortedArr[j + 1]) {
                    int temp = this.unsortedArr[j];
                    this.unsortedArr[j] = this.unsortedArr[j + 1];
                    this.unsortedArr[j + 1] = temp;
                }
            }
        }
        long endTime = System.nanoTime();

        int[] sortedArr = this.unsortedArr;

        return new SortingDetails(sortedArr, endTime - startTime);
    }
}
