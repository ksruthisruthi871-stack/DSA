public class TrappingRainwaterBruteForce {
    public static void main(String[] args) {
        int[] height = {4, 2, 0, 3, 2, 5};

        int n = height.length;
        long water = 0;

        for (int i = 0; i < n; i++) {
            int leftMax = height[i];
            int rightMax = height[i];

            for (int j = 0; j <= i; j++) {
                if (height[j] > leftMax) {
                    leftMax = height[j];
                }
            }

            for (int j = i; j < n; j++) {
                if (height[j] > rightMax) {
                    rightMax = height[j];
                }
            }

            water += Math.min(leftMax, rightMax) - height[i];
        }

        System.out.println("Trapped Water: " + water + " Units");
    }
}