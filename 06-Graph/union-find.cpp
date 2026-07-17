// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Union-Find (DSU) - Quản lý các tập hợp rời nhau
// Time: gần O(1) mỗi thao tác (path compression + union by size)
// Dấu hiệu: "gộp nhóm / cùng nhóm hay không / cây khung Kruskal" -> DSU
#include <bits/stdc++.h>
using namespace std;

struct DSU {
    vector<int> parent, sz;
    DSU(int n) : parent(n), sz(n, 1) {
        iota(parent.begin(), parent.end(), 0);   // ban đầu mỗi phần tử 1 nhóm
    }
    int find(int x) {                    // tìm gốc của nhóm chứa x
        if (parent[x] != x)
            parent[x] = find(parent[x]); // nén đường đi: trỏ thẳng về gốc
        return parent[x];
    }
    bool unite(int a, int b) {           // gộp 2 nhóm, false nếu đã cùng nhóm
        a = find(a); b = find(b);
        if (a == b) return false;
        if (sz[a] < sz[b]) swap(a, b);   // gộp nhóm nhỏ vào nhóm lớn
        parent[b] = a;
        sz[a] += sz[b];
        return true;
    }
};

int main() {
    DSU d(5);
    d.unite(0, 1);
    d.unite(1, 2);
    assert(d.find(0) == d.find(2));      // 0,1,2 cùng nhóm
    assert(d.find(3) != d.find(0));      // 3 nhóm riêng
    assert(!d.unite(0, 2));              // đã cùng nhóm -> false
    cout << "OK\n";
}
