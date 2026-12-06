
package Week13_DFS_BFS.LyThuyet;

import java.util.ArrayList;
import java.util.List;

public class Graph {
    int v; // Số lượng đỉnh
    List<List<Integer>> adjLists;

    public Graph(int v) {
        this.v = v;
        adjLists = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adjLists.add(new ArrayList<>());
        }
    }

    public void addEdge(int src, int dest) {
        adjLists.get(src).add(dest);
        adjLists.get(dest).add(src);
    }

    // Hàm tiện ích tạo nhanh đồ thị 5 đỉnh mẫu để test cho gọn
    public static Graph createSampleGraph() {
        Graph g = new Graph(5);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(0, 3);
        g.addEdge(1, 2);
        g.addEdge(2, 4);
        return g;
    }
}