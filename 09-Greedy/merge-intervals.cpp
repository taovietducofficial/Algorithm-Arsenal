// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Merge Intervals - Gộp các khoảng giao nhau
// Time: O(n log n) do sắp xếp | Space: O(n)
// Ý tưởng: sort theo điểm BẮT ĐẦU; khoảng sau giao khoảng trước -> nới rộng đuôi
// Dấu hiệu: "gộp / đếm khoảng thời gian chồng lấn" -> sort + quét 1 lượt
#include <bits/stdc++.h>
using namespace std;

vector<pair<int,int>> mergeIntervals(vector<pair<int,int>> a) {
    if (a.empty()) return {};
    sort(a.begin(), a.end());            // sort theo điểm bắt đầu
    vector<pair<int,int>> res = {a[0]};
    for (int i = 1; i < (int)a.size(); i++) {
        if (a[i].first <= res.back().second)   // giao với khoảng cuối -> gộp
            res.back().second = max(res.back().second, a[i].second);
        else
            res.push_back(a[i]);               // rời nhau -> mở khoảng mới
    }
    return res;
}

int main() {
    auto r = mergeIntervals({{1,3},{2,6},{8,10},{15,18}});
    assert((r == vector<pair<int,int>>{{1,6},{8,10},{15,18}}));
    auto r2 = mergeIntervals({{1,4},{4,5}});   // chạm nhau cũng gộp
    assert((r2 == vector<pair<int,int>>{{1,5}}));
    cout << "OK\n";
}
