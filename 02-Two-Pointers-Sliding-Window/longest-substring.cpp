// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Sliding Window - Chuỗi con dài nhất KHÔNG có ký tự lặp
// Time: O(n) | Space: O(k) với k = số ký tự khác nhau
// Dấu hiệu: "dài nhất/ngắn nhất" + "liên tiếp/chuỗi con" -> cửa sổ trượt
#include <bits/stdc++.h>
using namespace std;

int lengthOfLongestSubstring(const string& s) {
    unordered_map<char, int> last;       // vị trí xuất hiện cuối của ký tự
    int best = 0, left = 0;              // left = mép trái cửa sổ
    for (int right = 0; right < (int)s.size(); right++) {
        char c = s[right];
        // Ký tự c đã có TRONG cửa sổ -> co mép trái qua khỏi lần xuất hiện cũ
        if (last.count(c) && last[c] >= left)
            left = last[c] + 1;
        last[c] = right;
        best = max(best, right - left + 1); // cập nhật độ dài tốt nhất
    }
    return best;
}

int main() {
    assert(lengthOfLongestSubstring("abcabcbb") == 3); // "abc"
    assert(lengthOfLongestSubstring("bbbbb") == 1);    // "b"
    assert(lengthOfLongestSubstring("") == 0);
    cout << "OK\n";
}
