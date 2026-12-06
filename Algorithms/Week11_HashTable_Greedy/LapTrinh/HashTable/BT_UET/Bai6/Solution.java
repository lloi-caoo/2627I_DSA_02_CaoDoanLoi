package Week11_HashTable_Greedy.LapTrinh.HashTable.BT_UET.Bai6;

import java.util.*;

public class Solution {

    // Mỗi Node gồm giá trị và thứ tự được nhập vào.
    // index giúp TreeSet vẫn giữ được các giá trị trùng nhau.
    private static class Node implements Comparable<Node> {
        int value;
        int index;

        Node(int value, int index) {
            this.value = value;
            this.index = index;
        }

        @Override
        public int compareTo(Node other) {
            int compareValue = Integer.compare(this.value, other.value);

            if (compareValue != 0) {
                return compareValue;
            }

            return Integer.compare(this.index, other.index);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        TreeSet<Node> tree = new TreeSet<>();
        Node mid = null;
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < n; i++) {
            Node current = new Node(sc.nextInt(), i);
            int oldSize = tree.size();

            tree.add(current);

            // mid la ptu ơ giua ben phai neu chan
            // mid la ptu ơ giua neu le
            if (oldSize == 0) {
                mid = current;
            } else if (oldSize % 2 == 0
                    && current.compareTo(mid) < 0) {
                // Số phần tử đổi từ chẵn sang lẻ
                mid = tree.lower(mid);   // mid chi thay doi khi current < oldmid
            } else if (oldSize % 2 == 1
                    && current.compareTo(mid) > 0) {
                // Số phần tử đổi từ lẻ sang chẵn
                mid = tree.higher(mid);
            }

            double median;

            if (tree.size() % 2 == 1) {
                median = mid.value;
            } else {
                Node lowerMid = tree.lower(mid);
                median = ((long) lowerMid.value + mid.value) / 2.0;
            }

            output.append(median).append('\n');
        }

        System.out.print(output);
        sc.close();
    }
}
