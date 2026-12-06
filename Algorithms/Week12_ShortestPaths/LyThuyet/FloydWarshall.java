package Week12_ShortestPaths.LyThuyet;

public class FloydWarshall {
    static final int INF = (int) 1e8;

    static void floydWarshall(int[][] dist) {
        int V = dist.length;

        for (int k = 0; k < V; k++) {
            // Lấy trước tham chiếu hàng k để giảm truy xuất mảng 2 chiều nhiều lần
            int[] distK = dist[k];

            for (int i = 0; i < V; i++) {
                // 1. Bỏ qua hàng k (không tự đi qua chính nó)
                // 2. Chặn sớm: nếu không có đường từ i -> k thì bỏ qua toàn bộ vòng lặp j
                if (i == k || dist[i][k] == INF) {
                    continue;
                }

                int[] distI = dist[i];
                int distIK = distI[k];

                for (int j = 0; j < V; j++) {
                    // Tránh gọi hàm Math.min và kiểm tra điều kiện thừa
                    if (distK[j] != INF) {
                        int newDist = distIK + distK[j];
                        if (newDist < distI[j]) {
                            distI[j] = newDist;
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] dist = {
                {0,   4,   INF, 5,   INF},
                {INF, 0,   1,   INF, 6},
                {2,   INF, 0,   3,   INF},
                {INF, INF, 1,   0,   2},
                {1,   INF, INF, 4,   0}
        };

        floydWarshall(dist);

        // Dùng StringBuilder để gom kết quả và in một lần (nhanh hơn gọi System.out.print nhiều lần)
        StringBuilder sb = new StringBuilder();
        for (int[] row : dist) {
            for (int val : row) {
                sb.append(val == INF ? "INF" : val).append("\t");
            }
            sb.append("\n");
        }
        System.out.print(sb);
    }
}
