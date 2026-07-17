// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// BFS - Duyệt đồ thị theo chiều rộng (tìm đường NGẮN NHẤT trên đồ thị KHÔNG trọng số)
// Time: O(V + E) | Space: O(V)
// Dấu hiệu: "ít bước nhất / ngắn nhất" + cạnh không trọng số -> BFS

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class Bfs {
    // Trả về mảng khoảng cách từ src tới mọi đỉnh (-1 = không tới được)
    static int[] bfs(int n, int[][] adj, int src) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new ArrayDeque<>();
        dist[src] = 0;                   // đỉnh xuất phát cách chính nó 0 bước
        q.add(src);                      // bắt đầu lan từ src
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj[u])
                if (dist[v] == -1) {         // chưa thăm
                    dist[v] = dist[u] + 1;   // đi thêm 1 bước
                    q.add(v);
                }
        }
        return dist;
    }

    public static void main(String[] args) {
        // Đồ thị: 0-1, 0-2, 1-3, 2-3, 3-4
        int[][] adj = {{1, 2}, {0, 3}, {0, 3}, {1, 2, 4}, {3}};
        int[] d = bfs(5, adj, 0);
        assert d[4] == 3;    // 0 -> 1/2 -> 3 -> 4
        assert d[0] == 0;
        System.out.println("OK"); // chạy: java -ea Bfs
    }
}
