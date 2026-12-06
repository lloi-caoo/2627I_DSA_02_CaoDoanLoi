package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Scanner;

public class CheckForSubsequence {
    public static boolean isSubSeq(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int i = 0; // vị trí trong s1

        for (int j = 0; j < s2.length() && i < s1.length(); j++) {
            if (s1.charAt(i) == s2.charAt(j)) {
                i++;
            }
        }

        return i == s1.length();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        sc.close();
        System.out.println(isSubSeq(s1,s2));
    }
}
