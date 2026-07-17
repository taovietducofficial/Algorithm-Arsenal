# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# BFS - Duyệt đồ thị theo chiều rộng (tìm đường NGẮN NHẤT trên đồ thị KHÔNG trọng số)
# Time: O(V + E) | Space: O(V)
# Dấu hiệu: "ít bước nhất / ngắn nhất" + cạnh không trọng số -> BFS
from collections import deque

def bfs(n, adj, src):
    """Trả về mảng khoảng cách từ src tới mọi đỉnh (-1 = không tới được)."""
    dist = [-1] * n
    dist[src] = 0                    # đỉnh xuất phát cách chính nó 0 bước
    q = deque([src])                 # bắt đầu lan từ src
    while q:
        u = q.popleft()
        for v in adj[u]:
            if dist[v] == -1:            # chưa thăm
                dist[v] = dist[u] + 1    # đi thêm 1 bước
                q.append(v)
    return dist


if __name__ == "__main__":
    # Đồ thị: 0-1, 0-2, 1-3, 2-3, 3-4
    adj = [[1, 2], [0, 3], [0, 3], [1, 2, 4], [3]]
    d = bfs(5, adj, 0)
    assert d[4] == 3     # 0 -> 1/2 -> 3 -> 4
    assert d[0] == 0
    print("OK")
