import java.util.Arrays;

public class MergeArraysOptimized {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};

        int n = a.length;
        int m = b.length;

        int[] result = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                result[k] = a[i];
                i++;
            } else {
                result[k] = b[j];
                j++;
            }

            k++;
        }

        while (i < n) {
            result[k] = a[i];
            i++;
            k++;
        }

        while (j < m) {
            result[k] = b[j];
            j++;
            k++;
        }

        System.out.println(Arrays.toString(result));
    }
}