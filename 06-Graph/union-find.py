# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Union-Find (DSU) - Quản lý các tập hợp rời nhau
# Time: gần O(1) mỗi thao tác (path compression + union by size)
# Dấu hiệu: "gộp nhóm / cùng nhóm hay không / cây khung Kruskal" -> DSU

class DSU:
    def __init__(self, n):
        self.parent = list(range(n))    # ban đầu mỗi phần tử 1 nhóm
        self.sz = [1] * n

    def find(self, x):
        """Tìm gốc của nhóm chứa x (kèm nén đường đi)."""
        while self.parent[x] != x:
            self.parent[x] = self.parent[self.parent[x]]  # nén: nhảy 2 bậc
            x = self.parent[x]
        return x

    def unite(self, a, b):
        """Gộp 2 nhóm, False nếu đã cùng nhóm."""
        a, b = self.find(a), self.find(b)
        if a == b:
            return False
        if self.sz[a] < self.sz[b]:
            a, b = b, a                 # gộp nhóm nhỏ vào nhóm lớn
        self.parent[b] = a
        self.sz[a] += self.sz[b]
        return True


if __name__ == "__main__":
    d = DSU(5)
    d.unite(0, 1)
    d.unite(1, 2)
    assert d.find(0) == d.find(2)       # 0,1,2 cùng nhóm
    assert d.find(3) != d.find(0)       # 3 nhóm riêng
    assert not d.unite(0, 2)            # đã cùng nhóm -> False
    print("OK")
