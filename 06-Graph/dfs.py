# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# DFS - Duyệt đồ thị theo chiều sâu (đếm thành phần liên thông)
# Time: O(V + E) | Space: O(V)
# Dấu hiệu: "liên thông / vùng / đảo / chu trình" -> DFS
# ponytail: dùng stack thay đệ quy để né giới hạn recursion của Python (~1000)

def count_components(n, adj):
    """Đếm số thành phần liên thông của đồ thị vô hướng."""
    visited = [False] * n
    cnt = 0
    for start in range(n):
        if visited[start]:
            continue
        cnt += 1                        # gặp đỉnh chưa thăm -> 1 vùng mới
        stack = [start]                 # DFS bằng stack (thay đệ quy)
        visited[start] = True
        while stack:
            u = stack.pop()
            for v in adj[u]:
                if not visited[v]:
                    visited[v] = True
                    stack.append(v)     # đi sâu tới đỉnh kề chưa thăm
    return cnt


if __name__ == "__main__":
    # 5 đỉnh: {0,1,2} nối nhau, {3,4} nối nhau -> 2 vùng
    adj = [[1], [0, 2], [1], [4], [3]]
    assert count_components(5, adj) == 2
    assert count_components(3, [[], [], []]) == 3  # không cạnh -> 3 vùng
    print("OK")
