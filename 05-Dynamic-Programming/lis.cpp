// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// LIS - Dãy con tăng dài nhất (Longest Increasing Subsequence)
// Time: O(n log n) | Space: O(n)
// Ý tưởng: tails[k] = phần tử KẾT THÚC NHỎ NHẤT của dãy tăng độ dài k+1.
//          Với mỗi x: tìm vị trí đầu tiên >= x trong tails để thay (binary search).
#include <bits/stdc++.h>
using namespace std;

int lengthOfLIS(const vector<int>& a) {
    vector<int> tails;                       // luôn sắp xếp tăng
    for (int x : a) {
        // lower_bound = vị trí đầu tiên >= x
        auto it = lower_bound(tails.begin(), tails.end(), x);
        if (it == tails.end()) tails.push_back(x); // x lớn hơn tất cả -> nối dài LIS
        else *it = x;                        // thay để "kết thúc nhỏ hơn" -> dễ nối thêm
    }
    return tails.size();                     // độ dài LIS
}

int main() {
    assert(lengthOfLIS({10, 9, 2, 5, 3, 7, 101, 18}) == 4); // 2,3,7,18
    assert(lengthOfLIS({5, 4, 3}) == 1);
    assert(lengthOfLIS({}) == 0);
    cout << "OK\n";
}
