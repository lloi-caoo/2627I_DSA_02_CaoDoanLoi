package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

import java.util.Scanner;

public class Spider_steps {
    static int minStep(int h, int u, int d){
        if(u >= h){
            return 1;
        }
        if(u <= d){
            return -1;
        }

        int stepsBeforeLast = (h - u - 1)/ (u - d) + 1;
        return stepsBeforeLast + 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt();
        int u = sc.nextInt();
        int d = sc.nextInt();

        System.out.println(minStep(h,u,d));
        sc.close();
    }
}
