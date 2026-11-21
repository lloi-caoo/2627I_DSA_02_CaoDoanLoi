package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Arrays;

class Item{
    int val;
    int wt;
    double ratio;

    public Item(int val, int wt){
        this.val = val;
        this.wt = wt;
        this.ratio = (double) val/wt;
    }
}

public class Fractional_Knapsack {
    static double fractionalKnapsack(int[] val , int[] wt, int capacity){
        int n = val.length;
        Item[] items = new Item[n];
        for(int i = 0; i < n; i++){
            items[i] = new Item(val[i], wt[i]);
        }

        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double totalValue = 0.0;
        long currentWeight = 0;

        for(Item item : items){
            if(currentWeight >= capacity){
                break;
            }

            long remain = capacity - currentWeight;

            if(item.wt > remain){
                totalValue += item.ratio * remain;
                currentWeight += remain;
                break;
            }

            else{
                totalValue += item.val;
                currentWeight += item.wt;
            }

        }
        return totalValue;
    }
    public static void main(String[] args) {
        int[] val = new int[]{60,100,120};
        int[] wt = new int[]{10,20,30};
        int capacity = 50;
        System.out.println(fractionalKnapsack(val, wt, capacity));
    }
}


