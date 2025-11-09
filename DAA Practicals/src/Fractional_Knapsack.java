import java.util.*;

 class Fractional_Knapsack {
  static class Item {
        int value, weight;
        Item(int v, int w) { value = v; weight = w; }
    }

   public static double getMaxValue(int capacity, Item[] items) {
        Arrays.sort(items, (a, b) -> Double.compare((double)b.value / b.weight, (double)a.value / a.weight));
        double totalValue = 0.0;

        for (Item item : items) {
            if (capacity >= item.weight) {
                totalValue += item.value;
                capacity -= item.weight;
            } else {
                totalValue += item.value * ((double)capacity / item.weight);
                break;
            }
        }
        return totalValue;
    }

    public static void main(String[] args) {
        Item[] items = { new Item(60, 10), new Item(100, 20), new Item(120, 30) };
        int capacity = 50;
        System.out.println("Maximum value in knapsack = " + getMaxValue(capacity, items));
    }
}
