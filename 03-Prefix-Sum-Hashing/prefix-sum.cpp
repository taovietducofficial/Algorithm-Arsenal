// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Prefix Sum - Mảng cộng dồn, trả lời truy vấn tổng đoạn [l..r] trong O(1)
// Build: O(n) | Query: O(1) | Space: O(n)
// Dấu hiệu: NHIỀU truy vấn "tổng đoạn con" trên mảng KHÔNG đổi -> prefix sum
#include <bits/stdc++.h>
using namespace std;

int main() {
    vector<int> a = {2, 4, 1, 3, 5};
    int n = a.size();

    // pre[i] = tổng a[0..i-1], pre[0] = 0
    vector<long long> pre(n + 1, 0);
    for (int i = 0; i < n; i++)
        pre[i + 1] = pre[i] + a[i];

    // Tổng đoạn [l..r] (0-indexed) = pre[r+1] - pre[l]
    auto rangeSum = [&](int l, int r) { return pre[r + 1] - pre[l]; };

    assert(rangeSum(1, 3) == 8);   // 4 + 1 + 3
    assert(rangeSum(0, 4) == 15);  // toàn mảng
    assert(rangeSum(2, 2) == 1);   // 1 phần tử
    cout << "OK\n";
}
