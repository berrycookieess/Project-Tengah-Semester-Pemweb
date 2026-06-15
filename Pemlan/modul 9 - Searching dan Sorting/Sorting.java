import java.util.Arrays;
import java.util.Random;

public class Sorting {

    public static int[] bubble(int[] list) {
        int tukarAtauGeser = 0;

        for (int i = 0; i < list.length - 1; i++) {
            for (int k = i + 1; k < list.length; k++) {
                if (list[k] < list[i]) {
                    int t = list[i];
                    list[i] = list[k];
                    list[k] = t;

                    tukarAtauGeser++; // hitung pertukaran
                }
            }
        }

        System.out.println("Jumlah tukar (Bubble): " + tukarAtauGeser);
        return list;
    }

    public static int[] insertion(int[] list) {
        int tukarAtauGeser = 0;

        for (int i = 1; i < list.length; ++i) {
            int key = list[i];
            int k = i - 1;

            while (k >= 0 && list[k] > key) {
                list[k + 1] = list[k];
                k = k - 1;

                tukarAtauGeser++; // hitung pergeseran
            }

            list[k + 1] = key;
        }

        System.out.println("Jumlah geser (Insertion): " + tukarAtauGeser);
        return list;
    }

    public static int[] selection(int[] list) {
        int tukarAtauGeser = 0;

        for (int i = 0; i < list.length - 1; i++) {
            int minIndex = i;

            for (int k = i + 1; k < list.length; k++) {
                if (list[k] < list[minIndex]) {
                    minIndex = k;
                }
            }

            int t = list[minIndex];
            list[minIndex] = list[i];
            list[i] = t;

            tukarAtauGeser++;
        }

        System.out.println("Jumlah tukar (Selection): " + tukarAtauGeser);
        return list;
    }

    public static void main(String[] args) {
        int[] arr = new int[30];
        Random rand = new Random();

        for (int i = 0; i < arr.length; i++) {
            int angka;
            boolean sama;

            do {
                angka = rand.nextInt(100) + 1;
                sama = false;

                for (int j = 0; j < i; j++) {
                    if (arr[j] == angka) {
                        sama = true;
                        break;
                    }
                }
            } while (sama);

            arr[i] = angka;
        }

        System.out.println("tampilan array: " + Arrays.toString(arr));

        // sebelum sorting
        System.out.println("Data awal:");
        System.out.println(Arrays.toString(arr));

        // sorting (pilih salah satu)
        //int[] sorted = bubble(arr);
        //int[] sorted = insertion(arr);
        int[] sorted = selection(arr);

        // setelah sorting
        System.out.println("Data setelah sorting:");
        System.out.println(Arrays.toString(sorted));
    }
}