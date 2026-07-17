// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Two Pointers - Tìm cặp số có tổng = target trong mảng ĐÃ SẮP XẾP
// Time: O(n) | Space: O(1)
// Dấu hiệu: mảng sắp xếp + tìm CẶP thỏa điều kiện -> 2 con trỏ từ 2 đầu
#include <bits/stdc++.h>
using namespace std;

// Trả về cặp chỉ số (i, j), hoặc (-1, -1) nếu không có
pair<int, int> twoSum(const vector<int>& a, int target) {
    int l = 0, r = (int)a.size() - 1;    // 2 con trỏ từ 2 đầu
    while (l < r) {                      // dừng khi 2 con trỏ gặp nhau
        int sum = a[l] + a[r];           // tổng của cặp đang xét
        if (sum == target) return {l, r};
        if (sum < target) l++;           // tổng nhỏ quá -> tăng đầu trái
        else r--;                        // tổng lớn quá -> giảm đầu phải
    }
    return {-1, -1};
}

int main() {
    vector<int> a = {1, 2, 4, 6, 10};
    assert((twoSum(a, 8) == make_pair(1, 3)));   // 2 + 6 = 8
    assert((twoSum(a, 100) == make_pair(-1, -1)));
    cout << "OK\n";
}
