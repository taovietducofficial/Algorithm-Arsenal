// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Activity Selection - Chọn nhiều hoạt động nhất không trùng giờ (tham lam)
// Time: O(n log n) do sắp xếp | Space: O(1)
// Tham lam: LUÔN chọn hoạt động KẾT THÚC SỚM NHẤT -> chừa nhiều thời gian nhất
// Dấu hiệu: "chọn nhiều nhất các khoảng không giao nhau" -> sort theo giờ kết thúc
#include <bits/stdc++.h>
using namespace std;

// activities = danh sách {start, end}
int maxActivities(vector<pair<int,int>> a) {
    // Sắp xếp theo giờ KẾT THÚC tăng dần (mấu chốt của tham lam)
    sort(a.begin(), a.end(), [](auto& x, auto& y) { return x.second < y.second; });
    int cnt = 0, lastEnd = INT_MIN;
    for (auto [s, e] : a)
        if (s >= lastEnd) {   // không trùng với hoạt động đã chọn trước
            cnt++;
            lastEnd = e;      // cập nhật mốc kết thúc
        }
    return cnt;
}

int main() {
    // {1,4} {3,5} {0,6} {5,7} {8,9} -> chọn được {1,4} {5,7} {8,9}
    assert(maxActivities({{1,4},{3,5},{0,6},{5,7},{8,9}}) == 3);
    assert(maxActivities({}) == 0);
    cout << "OK\n";
}
