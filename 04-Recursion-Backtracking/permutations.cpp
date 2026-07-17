// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Permutations - Sinh tất cả hoán vị (quay lui)
// Time: O(n * n!) | Space: O(n) cho đệ quy + mảng đánh dấu
// Dấu hiệu: "liệt kê tất cả cách sắp xếp/chọn" -> backtracking
#include <bits/stdc++.h>
using namespace std;

void backtrack(vector<int>& nums, vector<int>& cur, vector<bool>& used,
               vector<vector<int>>& res) {
    if (cur.size() == nums.size()) {   // đủ n phần tử -> ghi nhận 1 hoán vị
        res.push_back(cur);
        return;
    }
    for (int i = 0; i < (int)nums.size(); i++) {
        if (used[i]) continue;         // đã dùng -> bỏ qua
        used[i] = true;                // CHỌN
        cur.push_back(nums[i]);
        backtrack(nums, cur, used, res);
        cur.pop_back();                // HỦY CHỌN (quay lui)
        used[i] = false;
    }
}

vector<vector<int>> permute(vector<int> nums) {
    vector<vector<int>> res;
    vector<int> cur;
    vector<bool> used(nums.size(), false);
    backtrack(nums, cur, used, res);
    return res;
}

int main() {
    auto res = permute({1, 2, 3});
    assert(res.size() == 6);           // 3! = 6 hoán vị
    assert((res[0] == vector<int>{1, 2, 3}));
    assert((res[5] == vector<int>{3, 2, 1}));
    cout << "OK\n";
}
