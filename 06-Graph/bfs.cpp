// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// BFS - Duyệt đồ thị theo chiều rộng (tìm đường NGẮN NHẤT trên đồ thị KHÔNG trọng số)
// Time: O(V + E) | Space: O(V)
// Dấu hiệu: "ít bước nhất / ngắn nhất" + cạnh không trọng số -> BFS
#include <bits/stdc++.h>
using namespace std;

// Trả về mảng khoảng cách từ src tới mọi đỉnh (-1 = không tới được)
vector<int> bfs(int n, const vector<vector<int>>& adj, int src) {
    vector<int> dist(n, -1);
    queue<int> q;
    dist[src] = 0;                        // đỉnh xuất phát cách chính nó 0 bước
    q.push(src);                          // bắt đầu lan từ src
    while (!q.empty()) {
        int u = q.front(); q.pop();
        for (int v : adj[u])
            if (dist[v] == -1) {          // chưa thăm
                dist[v] = dist[u] + 1;    // đi thêm 1 bước
                q.push(v);
            }
    }
    return dist;
}

int main() {
    // Đồ thị: 0-1, 0-2, 1-3, 2-3, 3-4
    vector<vector<int>> adj = {{1, 2}, {0, 3}, {0, 3}, {1, 2, 4}, {3}};
    auto d = bfs(5, adj, 0);
    assert(d[4] == 3);   // 0 -> 1/2 -> 3 -> 4
    assert(d[0] == 0);
    cout << "OK\n";
}
