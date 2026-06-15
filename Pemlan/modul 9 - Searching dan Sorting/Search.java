
public class Search {

     public static int linearSearch(int[] arr, int search) {
        int check = 0;

        for (int i = 0; i < arr.length; i++) {
            check++; // menghitung jumlah pemeriksaan

            if (arr[i] == search) {
                System.out.println("Linear check: " + check);
                return i;
            }
        }

        System.out.println("Linear check: " + check);
        return -1;
    }

    public static int binarySearch(int[] arr, int search) {
        int check = 0;
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            check++; // menghitung jumlah pemeriksaan

            int mid = low + (high - low) / 2;

            if (arr[mid] == search) {
                System.out.println("Binary check: " + check);
                return mid;
            }

            if (arr[mid] < search) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary check: " + check);
        return -1;
    }
public static void main(String[] args) {

    int[] arr = {
            1, 2, 5, 7, 10, 11, 15, 18, 19, 20,
            24, 25, 29, 30, 31, 33, 34, 47, 53, 54,
            66, 68, 75, 88, 89, 91, 93, 94, 96, 97
        };

        int hasil1 = linearSearch(arr, 88);
        System.out.println("Hasil linear search: " + hasil1);

        int hasil2 = linearSearch(arr, 3);
        System.out.println("Hasil linear search: " + hasil2);

        int hasil3 = binarySearch(arr, 88);
        System.out.println("Hasil binary search: " + hasil3);

        int hasil4 = binarySearch(arr, 3);
        System.out.println("Hasil binary search: " + hasil4);
    }
}