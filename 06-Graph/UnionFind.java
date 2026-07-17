// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Union-Find (DSU) - Quản lý các tập hợp rời nhau
// Time: gần O(1) mỗi thao tác (path compression + union by size)
// Dấu hiệu: "gộp nhóm / cùng nhóm hay không / cây khung Kruskal" -> DSU

public class UnionFind {
    int[] parent, sz;

    UnionFind(int n) {
        parent = new int[n];
        sz = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;               // ban đầu mỗi phần tử 1 nhóm
            sz[i] = 1;
        }
    }

    int find(int x) {                    // tìm gốc của nhóm chứa x
        if (parent[x] != x)
            parent[x] = find(parent[x]); // nén đường đi: trỏ thẳng về gốc
        return parent[x];
    }

    boolean unite(int a, int b) {        // gộp 2 nhóm, false nếu đã cùng nhóm
        a = find(a); b = find(b);
        if (a == b) return false;
        if (sz[a] < sz[b]) { int t = a; a = b; b = t; } // nhỏ gộp vào lớn
        parent[b] = a;
        sz[a] += sz[b];
        return true;
    }

    public static void main(String[] args) {
        UnionFind d = new UnionFind(5);
        d.unite(0, 1);
        d.unite(1, 2);
        assert d.find(0) == d.find(2);   // 0,1,2 cùng nhóm
        assert d.find(3) != d.find(0);   // 3 nhóm riêng
        assert !d.unite(0, 2);           // đã cùng nhóm -> false
        System.out.println("OK"); // chạy: java -ea UnionFind
    }
}
