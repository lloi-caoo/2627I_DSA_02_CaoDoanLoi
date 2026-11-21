package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Arrays;

public class smallest_subset_with_greater_Sum {
    private static int minSubset(int[] arr){
        int sum = 0;
        int n = arr.length;
        int curr = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
        }

        Arrays.sort(arr);
        for(int i = n - 1; i >= 0; i--){
            curr += arr[i];
            if(curr > sum - curr){
                return n - i;
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        int[] arr = new int[]{2, 17, 7, 3};
        System.out.println(minSubset(arr));
    }
}
