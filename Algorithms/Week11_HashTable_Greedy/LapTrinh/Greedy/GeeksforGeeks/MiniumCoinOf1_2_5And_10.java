// đồng xu tôi thiểu

package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Scanner;

public class MiniumCoinOf1_2_5And_10 {
    static int findMin(int n){
        int count = 0;

        while(n > 0){
            if(n >= 10){
                count++;
                n -= 10;
            }
            else if(n >= 5){
                count ++;
                n -= 5;
            }else if(n >= 2){
                count ++;
                n -= 2;
            }else{
                count ++;
                n -= 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(findMin(n));
        sc.close();
    }
}
