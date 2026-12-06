package Week12_ShortestPaths.LyThuyet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Dijkstra {
    // adj : dsach kề , src : đỉnh xuất phat
    static ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj , int src){
        int V = adj.size();  // so Đỉnh

        //hàng đơn uu tien ( Min) , luu kcach tam thoi từ src -> các đỉnh
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0])
        );

        // mang luu kc min từ src tới mỗi đỉnh
        ArrayList<Integer> dist = new ArrayList<>();
        for(int i = 0; i < V; i++){
            dist.add(Integer.MAX_VALUE);
        }

        // TH cua đỉnh src (base case)
        dist.set(src,0);
        pq.offer(new int[] {0,src});

        while(!pq.isEmpty()){
            int d = pq.peek()[0];   // temp_dist of src to u bang d
            int u = pq.peek()[1];   // dinh u
            pq.poll();

            // skip cac update old : so sanh temp_dist vs dist[u]
            if(d > dist.get(u)){
                continue;
            }

            // duyet danh sach ke cua dinh u
            for(ArrayList<Integer> x : adj.get(u)){
                int v = x.get(0);        // dinh v
                int weight = x.get(1);   // trọng số trực tiep tu u -> v

                if(dist.get(v) > d + weight){
                    dist.set(v,d + weight);
                    pq.offer(new int[]{dist.get(v), v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // khởi tạo dsach kề
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        adj.add(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 4)),
                new ArrayList<>(Arrays.asList(2, 8))
        )));

        adj.add(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 4)),
                new ArrayList<>(Arrays.asList(4, 6)),
                new ArrayList<>(Arrays.asList(2, 3))
        )));

        adj.add(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 8)),
                new ArrayList<>(Arrays.asList(3, 2)),
                new ArrayList<>(Arrays.asList(1, 3))
        )));

        adj.add(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(2, 2)),
                new ArrayList<>(Arrays.asList(4, 10))
        )));

        adj.add(new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 6)),
                new ArrayList<>(Arrays.asList(3, 10))
        )));

        int src = 0;

        ArrayList<Integer> dist = dijkstra(adj, src);

        System.out.println(dist);
    }
}
