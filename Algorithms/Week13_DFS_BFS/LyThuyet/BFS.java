package Week13_DFS_BFS.LyThuyet;

import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    public static void traverse(Graph g, int startV){
        boolean[] visited = new boolean[g.v];
        Queue<Integer> queue = new LinkedList<>();

        // đánh dấu thăm trước khi thêm vào queue
        visited[startV] = true;
        queue.add(startV);
        while(!queue.isEmpty()){
            int u = queue.poll();
            System.out.println(u + " ");

            for(int v : g.adjLists.get(u)){
                if(!visited[v]){
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
    }

    public static void main(String[] args) {
        Graph g = Graph.createSampleGraph();
        System.out.println("Ket qua duyet BFS tu dinh 0: ");
        traverse(g, 0);
    }
}
