package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Scanner;

public class Good_or_Bad_String {
    static boolean isGoodOrBad(String s){
        int count1 = 0;   // dem phu am
        int count2 = 0;   // dem nguyen am

        for(char c : s.toCharArray()){
            if(c == 'u' || c == 'e' || c == 'o' || c == 'a' || c == 'i'){
                count2 ++;
                count1 = 0;
            }else if(c == '?'){
                count1 ++;
                count2 ++;
            }else{
                count1 ++;
                count2 = 0;
            }

            if(count1 > 3 || count2 > 5){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        System.out.println(isGoodOrBad(s));

        sc.close();
    }
}
