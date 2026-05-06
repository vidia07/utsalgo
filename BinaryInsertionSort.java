public class BinaryInsertionSort {

    public static int binarySearch(int[] arr, int key, int low, int high) {
        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] > key) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    public static void binaryInsertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];

            // cari posisi pakai binary search
            int pos = binarySearch(arr, key, 0, i - 1);

            // geser elemen
            int j = i;
            while (j > pos) {
                arr[j] = arr[j - 1];
                j--;
            }

            arr[pos] = key;
        }
    }

    public static void main(String[] args) {
        int[] data = {37, 23, 0, 17, 12, 72, 31};

        System.out.print("Sebelum: ");
        for (int num : data) System.out.print(num + " ");

        binaryInsertionSort(data);

        System.out.print("\nSesudah: ");
        for (int num : data) System.out.print(num + " ");
    }
}