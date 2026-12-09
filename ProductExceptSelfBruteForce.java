import java.util.Arrays;

public class ProductExceptSelfBruteForce {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        long[] result = new long[arr.length];

        for (int i = 0; i < arr.length; i++) {
            long product = 1;

            for (int j = 0; j < arr.length; j++) {
                if (i != j) {
                    product *= arr[j];
                }
            }

            result[i] = product;
        }

        System.out.println(Arrays.toString(result));
    }
}