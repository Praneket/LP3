import java.util.*;

public class ZeroOneKnapsack {

    // Function to solve 0-1 Knapsack using Dynamic Programming
    public static int knapsack(int[] weight, int[] value, int n, int W) {
        int[][] dp = new int[n + 1][W + 1];

        // Build table dp[][] bottom-up
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= W; w++) {
                if (weight[i - 1] <= w) {
                    // Take maximum of including or excluding current item
                    dp[i][w] = Math.max(value[i - 1] + dp[i - 1][w - weight[i - 1]],
                                        dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][W]; // Final answer: maximum value for n items and capacity W
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] value = new int[n];
        int[] weight = new int[n];

        System.out.println("Enter value and weight of each item:");
        for (int i = 0; i < n; i++) {
            System.out.print("Item " + (i + 1) + " value: ");
            value[i] = sc.nextInt();
            System.out.print("Item " + (i + 1) + " weight: ");
            weight[i] = sc.nextInt();
        }

        System.out.print("Enter capacity of knapsack: ");
        int W = sc.nextInt();

        int maxValue = knapsack(weight, value, n, W);
        System.out.println("\nMaximum value in knapsack = " + maxValue);

        sc.close();
    }
}
