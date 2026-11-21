package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Scanner;

public class MessageSpreading {
    static int minimumMessage(int n){
        return 2*n - 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(minimumMessage(n));
        sc.close();
    }
}
