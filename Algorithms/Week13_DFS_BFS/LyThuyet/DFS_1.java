// dfs cách 1 này sẽ thêm tất cả các đỉnh kề của đỉnh dc pop ra vào stack
// stack có thể chứa các đỉnh trùng

package Week13_DFS_BFS.LyThuyet;

import java.util.List;
import java.util.Stack;

public class DFS_1 {

    // Thuật toán DFS Cách 1: Đẩy tất cả đỉnh kề chưa thăm vào Stack
    public static void traverse(Graph g, int startV) {
        boolean[] visited = new boolean[g.v];
        Stack<Integer> stack = new Stack<>();

        stack.push(startV);

        while (!stack.isEmpty()) {
            int v = stack.pop();

            if (!visited[v]) {
                visited[v] = true;
                System.out.print(v + " ");

                List<Integer> neighbors = g.adjLists.get(v);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int adj = neighbors.get(i);
                    if (!visited[adj]) {
                        stack.push(adj);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Graph g = Graph.createSampleGraph(); // Gọi đồ thị dùng chung

        System.out.println("Ket qua DFS Cach 1:");
        traverse(g, 0);
    }
}