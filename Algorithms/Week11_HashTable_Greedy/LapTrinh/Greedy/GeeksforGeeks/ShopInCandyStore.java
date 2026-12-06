package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.ArrayList;
import java.util.Arrays;

public class ShopInCandyStore {
    public static ArrayList<Integer> minMaxCandy(int[] prices, int k) {
        // code here
        Arrays.sort(prices);
        ArrayList<Integer> list = new ArrayList<Integer>();
        int n = prices.length;

        int l = 0;
        int r = n - 1;
        int min = 0;
        int max = 0;
        while(l <= r){
            min += prices[l];
            r = r - k ;
            l++;
        }

        l = 0;
        r = n - 1;

        while(l <= r){
            max += prices[r];
            r--;
            l = l + k ;
        }

        list.add(min);
        list.add(max);

        return list;
    }

    public static void main(String[] args) {
        int[] prices = new int[]{3,2,1,4};
        int k = 2;
        System.out.println(minMaxCandy(prices,k));
    }
}
