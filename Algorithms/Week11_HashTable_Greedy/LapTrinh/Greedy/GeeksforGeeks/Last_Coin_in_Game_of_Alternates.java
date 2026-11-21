package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

public class Last_Coin_in_Game_of_Alternates {
    public static int coin(int[] arr){
        int n = arr.length;
        int l = 0;
        int r = n - 1;
        while(r > l){
            if(arr[l] >= arr[r]){
                l++;
            }else{
                r--;
            }
        }
        return arr[l];
    }
    public static void main(String[] args) {
        int[] arr = new int[]{5,3,1,6,9};
        System.out.println(coin(arr));
    }
}
