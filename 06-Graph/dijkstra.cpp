// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Dijkstra - Đường đi ngắn nhất từ 1 đỉnh (trọng số KHÔNG ÂM)
// Time: O(E log V) với priority queue | Space: O(V + E)
// Dấu hiệu: "đường ngắn nhất" + cạnh CÓ trọng số dương -> Dijkstra
#include <bits/stdc++.h>
using namespace std;
const long long INF = LLONG_MAX;

// adj[u] = danh sách {v, w}: cạnh u->v trọng số w
vector<long long> dijkstra(int n, const vector<vector<pair<int,int>>>& adj, int src) {
    vector<long long> dist(n, INF);
    // min-heap chứa {khoảng cách, đỉnh} -> luôn lấy đỉnh gần nhất trước
    priority_queue<pair<long long,int>, vector<pair<long long,int>>, greater<>> pq;
    dist[src] = 0;                        // đỉnh xuất phát cách chính nó 0
    pq.push({0, src});                    // đưa src vào heap để bắt đầu
    while (!pq.empty()) {
        auto [d, u] = pq.top(); pq.pop();
        if (d > dist[u]) continue;        // bản ghi cũ (đã có đường ngắn hơn) -> bỏ
        for (auto [v, w] : adj[u])
            if (dist[u] + w < dist[v]) {  // tìm được đường ngắn hơn tới v
                dist[v] = dist[u] + w;
                pq.push({dist[v], v});
            }
    }
    return dist;
}

int main() {
    // 0 --1--> 1 --2--> 2, 0 --5--> 2
    vector<vector<pair<int,int>>> adj(3);
    adj[0] = {{1, 1}, {2, 5}};
    adj[1] = {{2, 2}};
    auto d = dijkstra(3, adj, 0);
    assert(d[2] == 3);   // đi 0->1->2 (1+2) rẻ hơn 0->2 (5)
    assert(d[1] == 1);
    cout << "OK\n";
}
