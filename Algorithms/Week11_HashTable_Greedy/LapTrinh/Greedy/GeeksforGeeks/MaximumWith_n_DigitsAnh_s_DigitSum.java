package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Scanner;

public class MaximumWith_n_DigitsAnh_s_DigitSum {
    static String findLargest(int n , int s){
        if (s > 9 * n) return "-1";
        if (n > 1 && s == 0) return "-1";

        StringBuilder sb = new StringBuilder();

        while (n > 0) {
            int digit = Math.min(s, 9);
            sb.append(digit);
            s -= digit;
            n--;
        }

        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = sc.nextInt();
        sc.close();

        System.out.println(findLargest(n,s));
    }
}
