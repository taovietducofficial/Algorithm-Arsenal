// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// DFS - Duyệt đồ thị theo chiều sâu (đếm thành phần liên thông)
// Time: O(V + E) | Space: O(V)
// Dấu hiệu: "liên thông / vùng / đảo / chu trình" -> DFS

public class Dfs {
    static void dfs(int u, int[][] adj, boolean[] visited) {
        visited[u] = true;                    // đánh dấu đã thăm
        for (int v : adj[u])
            if (!visited[v]) dfs(v, adj, visited); // đi sâu tới đỉnh kề chưa thăm
    }

    // Đếm số thành phần liên thông của đồ thị vô hướng
    static int countComponents(int n, int[][] adj) {
        boolean[] visited = new boolean[n];
        int cnt = 0;
        for (int u = 0; u < n; u++)
            if (!visited[u]) {                // gặp đỉnh chưa thăm -> 1 vùng mới
                cnt++;
                dfs(u, adj, visited);         // thăm hết cả vùng
            }
        return cnt;
    }

    public static void main(String[] args) {
        // 5 đỉnh: {0,1,2} nối nhau, {3,4} nối nhau -> 2 vùng
        int[][] adj = {{1}, {0, 2}, {1}, {4}, {3}};
        assert countComponents(5, adj) == 2;
        assert countComponents(3, new int[][]{{}, {}, {}}) == 3; // không cạnh
        System.out.println("OK"); // chạy: java -ea Dfs
    }
}
