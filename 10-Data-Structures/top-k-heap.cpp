// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Top-K với Heap - Tìm k phần tử LỚN NHẤT bằng MIN-heap kích thước k
// Time: O(n log k) | Space: O(k)
// Ý tưởng: giữ min-heap k phần tử; phần tử mới lớn hơn ĐỈNH (nhỏ nhất trong heap)
//          thì thay thế. Cuối cùng heap chứa đúng k phần tử lớn nhất.
// Dấu hiệu: "k lớn nhất/nhỏ nhất/thường gặp nhất" + n rất lớn -> heap kích thước k
#include <bits/stdc++.h>
using namespace std;

vector<int> topK(const vector<int>& a, int k) {
    // min-heap: đỉnh là phần tử NHỎ NHẤT trong k phần tử đang giữ
    priority_queue<int, vector<int>, greater<>> pq;
    for (int x : a) {
        pq.push(x);
        if ((int)pq.size() > k) pq.pop(); // quá k -> loại phần tử nhỏ nhất
    }
    vector<int> res;
    while (!pq.empty()) { res.push_back(pq.top()); pq.pop(); }
    sort(res.rbegin(), res.rend());       // trả về giảm dần cho dễ đọc
    return res;
}

int main() {
    assert((topK({3, 1, 5, 12, 2, 11}, 3) == vector<int>{12, 11, 5}));
    assert((topK({1, 2}, 5) == vector<int>{2, 1})); // k > n vẫn ổn
    cout << "OK\n";
}
