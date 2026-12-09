import java.util.Arrays;

public class MergeArraysBruteForce {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};

        int[] result = new int[a.length + b.length];

        for (int i = 0; i < a.length; i++) {
            result[i] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            result[a.length + i] = b[i];
        }

        Arrays.sort(result);

        System.out.println(Arrays.toString(result));
    }
}