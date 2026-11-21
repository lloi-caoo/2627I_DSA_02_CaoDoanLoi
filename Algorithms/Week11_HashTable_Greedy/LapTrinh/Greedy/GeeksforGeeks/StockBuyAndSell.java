package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

public class StockBuyAndSell {
    static int maxProfix(int[] prices){
        int n = prices.length;
        int minp = prices[0];
        int res = 0;
        for(int i = 1; i < n; i++){
            if(i == n){
                res = Math.max(prices[i] - minp, res);
            }

            if(prices[i] > minp){
                res = Math.max(prices[i] - minp,res);
            }
            else{
                minp = prices[i];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] prices = new int[]{7, 10, 1, 3, 6, 9, 2};
        System.out.println(maxProfix(prices));
    }
}
