// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Longest Palindromic Substring - Chuỗi con đối xứng dài nhất (expand around center)
// Time: O(n^2) | Space: O(1)
// Ý tưởng: mỗi palindrome có 1 TÂM (1 ký tự hoặc khe giữa 2 ký tự) -> thử 2n-1 tâm,
//          từ tâm nở rộng ra 2 phía chừng nào còn đối xứng.
#include <bits/stdc++.h>
using namespace std;

string longestPalindrome(const string& s) {
    if (s.empty()) return "";
    int bestL = 0, bestLen = 1;

    // Nở rộng từ tâm (l, r), trả về sau khi cập nhật kết quả tốt nhất
    auto expand = [&](int l, int r) {
        while (l >= 0 && r < (int)s.size() && s[l] == s[r]) { l--; r++; }
        // dừng khi hết đối xứng -> đoạn đúng là (l+1 .. r-1)
        if (r - l - 1 > bestLen) { bestL = l + 1; bestLen = r - l - 1; }
    };

    for (int i = 0; i < (int)s.size(); i++) {
        expand(i, i);       // tâm là 1 ký tự (palindrome độ dài lẻ)
        expand(i, i + 1);   // tâm là khe giữa 2 ký tự (độ dài chẵn)
    }
    return s.substr(bestL, bestLen);
}

int main() {
    assert(longestPalindrome("babad") == "bab");  // hoặc "aba" đều đúng
    assert(longestPalindrome("cbbd") == "bb");
    assert(longestPalindrome("a") == "a");
    cout << "OK\n";
}
