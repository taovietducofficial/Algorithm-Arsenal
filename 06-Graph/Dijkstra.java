// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Dijkstra - Đường đi ngắn nhất từ 1 đỉnh (trọng số KHÔNG ÂM)
// Time: O(E log V) với priority queue | Space: O(V + E)
// Dấu hiệu: "đường ngắn nhất" + cạnh CÓ trọng số dương -> Dijkstra

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    // adj.get(u) = danh sách {v, w}: cạnh u->v trọng số w
    static long[] dijkstra(int n, List<List<int[]>> adj, int src) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        // min-heap chứa {khoảng cách, đỉnh} -> luôn lấy đỉnh gần nhất trước
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        dist[src] = 0;                       // đỉnh xuất phát cách chính nó 0
        pq.add(new long[]{0, src});          // đưa src vào heap để bắt đầu
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];
            if (d > dist[u]) continue;       // bản ghi cũ -> bỏ
            for (int[] e : adj.get(u)) {
                int v = e[0], w = e[1];
                if (dist[u] + w < dist[v]) { // tìm được đường ngắn hơn tới v
                    dist[v] = dist[u] + w;
                    pq.add(new long[]{dist[v], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // 0 --1--> 1 --2--> 2, 0 --5--> 2
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < 3; i++) adj.add(new ArrayList<>());
        adj.get(0).add(new int[]{1, 1});
        adj.get(0).add(new int[]{2, 5});
        adj.get(1).add(new int[]{2, 2});
        long[] d = dijkstra(3, adj, 0);
        assert d[2] == 3;    // đi 0->1->2 (1+2) rẻ hơn 0->2 (5)
        assert d[1] == 1;
        System.out.println("OK"); // chạy: java -ea Dijkstra
    }
}
