// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Subarray Sum Equals K - Đếm số đoạn con có tổng = k (prefix sum + hash map)
// Time: O(n) | Space: O(n)
// Ý tưởng: tổng đoạn [i..j] = pre[j] - pre[i-1] = k  <=>  pre[i-1] = pre[j] - k
//          -> vừa duyệt vừa đếm xem prefix (pre[j] - k) đã xuất hiện bao nhiêu lần
#include <bits/stdc++.h>
using namespace std;

int subarraySumK(const vector<int>& a, int k) {
    unordered_map<long long, int> cnt;   // đếm số lần mỗi prefix sum xuất hiện
    cnt[0] = 1;                          // prefix rỗng (tổng 0) xuất hiện 1 lần
    long long pre = 0;
    int ans = 0;
    for (int x : a) {
        pre += x;                        // prefix sum tới phần tử hiện tại
        if (cnt.count(pre - k))          // có bao nhiêu điểm bắt đầu hợp lệ
            ans += cnt[pre - k];
        cnt[pre]++;                      // ghi nhận prefix hiện tại
    }
    return ans;
}

int main() {
    assert(subarraySumK({1, 1, 1}, 2) == 2);        // [1,1] và [1,1]
    assert(subarraySumK({1, 2, 3}, 3) == 2);        // [1,2] và [3]
    assert(subarraySumK({1, -1, 1, -1}, 0) == 4);   // hoạt động cả với số âm
    cout << "OK\n";
}
