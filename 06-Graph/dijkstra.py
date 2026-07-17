# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Dijkstra - Đường đi ngắn nhất từ 1 đỉnh (trọng số KHÔNG ÂM)
# Time: O(E log V) với heap | Space: O(V + E)
# Dấu hiệu: "đường ngắn nhất" + cạnh CÓ trọng số dương -> Dijkstra
import heapq

def dijkstra(n, adj, src):
    """adj[u] = danh sách (v, w): cạnh u->v trọng số w."""
    INF = float("inf")
    dist = [INF] * n
    dist[src] = 0                        # đỉnh xuất phát cách chính nó 0
    pq = [(0, src)]                      # min-heap (khoảng cách, đỉnh)
    while pq:
        d, u = heapq.heappop(pq)         # lấy đỉnh gần nhất
        if d > dist[u]:
            continue                     # bản ghi cũ (đã có đường ngắn hơn) -> bỏ
        for v, w in adj[u]:
            if d + w < dist[v]:          # tìm được đường ngắn hơn tới v
                dist[v] = d + w
                heapq.heappush(pq, (dist[v], v))
    return dist


if __name__ == "__main__":
    # 0 --1--> 1 --2--> 2, 0 --5--> 2
    adj = [[(1, 1), (2, 5)], [(2, 2)], []]
    d = dijkstra(3, adj, 0)
    assert d[2] == 3     # đi 0->1->2 (1+2) rẻ hơn 0->2 (5)
    assert d[1] == 1
    print("OK")
