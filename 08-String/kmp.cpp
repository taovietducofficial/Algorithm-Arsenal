// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// KMP - Tìm chuỗi con pattern trong text, KHÔNG quay lui text
// Time: O(n + m) | Space: O(m)
// Ý tưởng: fail[i] = độ dài tiền tố = hậu tố dài nhất của pattern[0..i]
//          Khi lệch, nhảy pattern về fail[j-1] thay vì quay lại đầu.
#include <bits/stdc++.h>
using namespace std;

// Trả về vị trí xuất hiện ĐẦU TIÊN của pat trong text, -1 nếu không có
int kmpSearch(const string& text, const string& pat) {
    int n = text.size(), m = pat.size();
    if (m == 0) return 0;

    // Bước 1: xây bảng fail (failure function)
    vector<int> fail(m, 0);
    for (int i = 1, j = 0; i < m; i++) {
        while (j > 0 && pat[i] != pat[j]) j = fail[j - 1]; // lệch -> lùi theo fail
        if (pat[i] == pat[j]) j++;
        fail[i] = j;
    }

    // Bước 2: quét text, dùng fail để không quay lui
    for (int i = 0, j = 0; i < n; i++) {
        while (j > 0 && text[i] != pat[j]) j = fail[j - 1]; // lệch -> lùi pattern
        if (text[i] == pat[j]) j++;
        if (j == m) return i - m + 1;    // khớp đủ m ký tự -> tìm thấy
    }
    return -1;
}

int main() {
    assert(kmpSearch("ababcabcabababd", "ababd") == 10);
    assert(kmpSearch("hello", "ll") == 2);
    assert(kmpSearch("abc", "xyz") == -1);
    cout << "OK\n";
}
