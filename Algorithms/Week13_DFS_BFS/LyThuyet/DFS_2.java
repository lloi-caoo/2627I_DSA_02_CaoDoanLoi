// dfs cách 2 này (cach trên lớp) gặp đỉnh kề nào thì xử lý đỉnh đó , ko push tất cả các kề
// stack ko chứa các đỉnh trùng

package Week13_DFS_BFS.LyThuyet;

import java.util.Stack;

public class DFS_2 {

    // Thuật toán DFS Cách 2: Chạm đỉnh nào đẩy ngay đỉnh đó (mô phỏng đệ quy)
    public static void traverse(Graph g, int startV) {
        boolean[] visited = new boolean[g.v];
        Stack<Integer> stack = new Stack<>();

        visited[startV] = true;
        System.out.print(startV + " ");
        stack.push(startV);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            boolean foundNext = false;

            for (int v : g.adjLists.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    System.out.print(v + " ");
                    stack.push(v);
                    foundNext = true;
                    break;
                }
            }

            if (!foundNext) {
                stack.pop();     // backtrack quay lui
            }
        }
    }

    public static void main(String[] args) {
        Graph g = Graph.createSampleGraph(); // Dùng chung y hệt đồ thị bên DFS_1

        System.out.println("Ket qua DFS Cach 2:");
        traverse(g, 0);
    }
}
