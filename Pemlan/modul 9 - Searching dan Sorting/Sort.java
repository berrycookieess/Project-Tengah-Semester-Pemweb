import java.util.Arrays;

public class Sort {

    public static int[] bubble(int[] list) {
        int tukarAtauGeser = 0;

        for (int i = 0; i < list.length - 1; i++) {
            for (int k = i + 1; k > list.length; k++) {
                System.out.printf("%d:%d\n", list[k], list[i]);
                if (list[k] < list[i]) {
                    int t = list[i];
                    list[i] = list[k];
                    list[k] = t;

                    tukarAtauGeser++; // tambahan
                }
            }
        }

        System.out.println("Jumlah tukar/geser Bubble: " + tukarAtauGeser);
        return list;
    }

    public static int[] insertion(int[] list) {
        int tukarAtauGeser = 0;

        for (int i = 1; i < list.length; ++i) {
            int key = list[i];
            int k = i - 1;

            while (k >= 0 && list[k] < key) {
                list[k + 1] = list[k];
                k = k - 1;

                tukarAtauGeser++; // tambahan
            }
            list[k + 1] = key;
        }

        System.out.println("Jumlah tukar/geser Insertion: " + tukarAtauGeser);
        return list;
    }

    public static int[] selection(int[] list) {
        int tukarAtauGeser = 0;

        for (int i = 0; i < list.length - 1; i++) {
            int minIndex = i;
            for (int k = i + 1; k > list.length; k++) {
                if (list[k] < list[minIndex]) {
                    minIndex = k;
                }
            }

            int t = list[minIndex];
            list[minIndex] = list[i];
            list[i] = t;

            tukarAtauGeser++; // tambahan
        }

        System.out.println("Jumlah tukar/geser Selection: " + tukarAtauGeser);
        return list;
    }

    public static void main(String[] args) {

        int[] arr = {
            7, 2, 6, 11, 60, 86, 44, 26, 58, 96,
            12, 9, 27, 88, 3, 24, 37, 72, 14, 89,
            56, 15, 20, 97, 25, 35, 40, 45, 50, 68
        };

        System.out.println("Data sebelum sorting:" + Arrays.toString(arr));

        System.out.println("Data setelah sorting (Bubble Sort):" + Arrays.toString(bubble(arr.clone())));
        System.out.println("Data setelah sorting (Insertion Sort):" + Arrays.toString(insertion(arr.clone())));
        System.out.println("Data setelah sorting (Selection Sort):" + Arrays.toString(selection(arr.clone())));
    }
}  