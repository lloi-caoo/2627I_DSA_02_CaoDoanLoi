package Week11_HashTable_Greedy.LapTrinh.HashTable.BT_UET.Bai4;

import java.io.*;
import java.util.*;


class Result {

    /*
     * Complete the 'pairs' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER k
     *  2. INTEGER_ARRAY arr
     */

    public static int pairs(int k, List<Integer> arr) {
        // Write your code here
        int count = 0;
        HashSet<Integer> hs = new HashSet<>(arr);
        for(int x : arr){
            long val = (long) x + k;
            if(val <= Integer.MAX_VALUE && hs.contains((int) val)){
                count++;
            }
        }
        return count;
    }

}

public class Pairs {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        List<Integer> arr = new ArrayList<>();
        for(int i = 0; i < n; i++){
            arr.add(sc.nextInt());
        }
        System.out.println(Result.pairs(k,arr));
        sc.close();
    }
}

