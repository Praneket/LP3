import java.util.*;

class Item {
    int value, weight;

    Item(int value, int weight) {
        this.value = value;
        this.weight = weight;
    }
}

public class FractionalKnapsack {

    public static double getMaxValue(Item[] items, int capacity) {
        // Step 1: Sort items by value/weight ratio (descending)
        Arrays.sort(items, (a, b) -> Double.compare((double)b.value / b.weight, (double)a.value / a.weight));

        double totalValue = 0.0;
        int currentWeight = 0;

        // Step 2: Pick items
        for (Item item : items) {
            if (currentWeight + item.weight <= capacity) {
                // If item can fit completely
                currentWeight += item.weight;
                totalValue += item.value;
            } else {
                // Take the remaining fraction
                int remainingWeight = capacity - currentWeight;
                double fraction = (double) remainingWeight / item.weight;
                totalValue += item.value * fraction;
                break; // Knapsack is full
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value and weight of item " + (i + 1) + ": ");
            int value = sc.nextInt();
            int weight = sc.nextInt();
            items[i] = new Item(value, weight);
        }

        System.out.print("Enter capacity of knapsack: ");
        int capacity = sc.nextInt();

        double maxValue = getMaxValue(items, capacity);
        System.out.printf("Maximum value in knapsack = %.2f\n", maxValue);

        sc.close();
    }
}
