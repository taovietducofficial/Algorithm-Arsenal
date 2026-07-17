// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// 0/1 Knapsack - Cái túi: chọn đồ vật (mỗi cái 1 lần) tối đa giá trị, không quá tải trọng
// Time: O(n * W) | Space: O(W) (tối ưu 1 chiều)
// Dấu hiệu: "chọn/không chọn từng món" + ràng buộc tổng trọng lượng -> DP cái túi
#include <bits/stdc++.h>
using namespace std;

// w[i] = trọng lượng, v[i] = giá trị, W = tải trọng tối đa
int knapsack(const vector<int>& w, const vector<int>& v, int W) {
    // dp[j] = giá trị lớn nhất với tải trọng j
    vector<int> dp(W + 1, 0);
    for (int i = 0; i < (int)w.size(); i++)
        // Duyệt NGƯỢC để mỗi món chỉ được chọn 1 lần
        for (int j = W; j >= w[i]; j--)
            dp[j] = max(dp[j],               // không chọn món i
                        dp[j - w[i]] + v[i]); // chọn món i
    return dp[W];
}

int main() {
    // 3 món: (w=1,v=6), (w=2,v=10), (w=3,v=12), túi W=5
    assert(knapsack({1, 2, 3}, {6, 10, 12}, 5) == 22); // chọn món 2+3
    assert(knapsack({5}, {100}, 4) == 0);              // không nhét vừa
    cout << "OK\n";
}
