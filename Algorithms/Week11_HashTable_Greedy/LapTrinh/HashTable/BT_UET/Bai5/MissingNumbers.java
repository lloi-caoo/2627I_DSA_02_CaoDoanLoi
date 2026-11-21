package Week11_HashTable_Greedy.LapTrinh.HashTable.BT_UET.Bai5;

import java.util.*;

public class MissingNumbers {
    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int x : arr) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        Set<Integer> missing = new HashSet<>();

        for (int y : brr) {
            int remaining = map.getOrDefault(y, 0);

            if (remaining > 0) {
                map.put(y, remaining - 1);
            } else {
                missing.add(y);
            }
        }

        List<Integer> result = new ArrayList<>(missing);
        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> arr = new ArrayList<>();
        List<Integer> brr = new ArrayList<>();

        int na = sc.nextInt();
        for(int i = 0; i < na; i++){
            arr.add(sc.nextInt());
        }
        int nb = sc.nextInt();
        for(int i = 0 ; i < nb; i++){
            brr.add(sc.nextInt());
        }

        System.out.println(missingNumbers(arr, brr));
        sc.close();
    }
}
