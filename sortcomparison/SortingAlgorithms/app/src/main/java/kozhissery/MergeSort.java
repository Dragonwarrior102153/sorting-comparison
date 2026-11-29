package kozhissery;

public class MergeSort extends Sort {
    public MergeSort() {
        super();
    }

    public MergeSort(int[] unsortedArr) {
        super(unsortedArr);
    }

    private static void mergeSort(int[] arr, int low, int high) {
        if (low < high) {
            int mid = (int) (low + high) / 2;

            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);

            merge(arr, low, mid, high);
        }
    }

    private static void merge(int[] arr, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {

            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= high) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        System.arraycopy(temp, 0, arr, low, temp.length);

    }

    @Override
    public SortingDetails sort() {
        long startTime = System.nanoTime();
        mergeSort(this.unsortedArr, 0, this.unsortedArr.length - 1);
        long endTime = System.nanoTime();

        int[] sortedArr = this.unsortedArr;
        return new SortingDetails(sortedArr, endTime - startTime);
    }
}
