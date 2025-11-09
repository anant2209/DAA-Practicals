public class Knapsack01 {

   public static int knapSack(int capacity, int[] weights, int[] values, int itemCount) {
        int[][] dp = new int[itemCount + 1][capacity + 1];

        for (int i = 1; i <= itemCount; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (weights[i - 1] <= w)
                    dp[i][w] = Math.max(values[i - 1] + dp[i - 1][w - weights[i - 1]], dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }
        return dp[itemCount][capacity];
    }

    public static void main(String[] args) {
        int[] values = {60, 100, 120};
        int[] weights = {10, 20, 30};
        int capacity = 50;

        int maxValue = knapSack(capacity, weights, values, values.length);
        System.out.println("Maximum value in knapsack = " + maxValue);
    }
}
