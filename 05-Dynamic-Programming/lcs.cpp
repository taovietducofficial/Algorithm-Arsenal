// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// LCS - Dãy con chung dài nhất (Longest Common Subsequence)
// Time: O(m * n) | Space: O(m * n)
// Công thức: dp[i][j] = LCS của s[0..i-1] và t[0..j-1]
//   s[i-1] == t[j-1]  -> dp[i][j] = dp[i-1][j-1] + 1  (khớp -> nối thêm)
//   ngược lại         -> dp[i][j] = max(dp[i-1][j], dp[i][j-1])
#include <bits/stdc++.h>
using namespace std;

int lcs(const string& s, const string& t) {
    int m = s.size(), n = t.size();
    vector<vector<int>> dp(m + 1, vector<int>(n + 1, 0));
    for (int i = 1; i <= m; i++)
        for (int j = 1; j <= n; j++)
            if (s[i - 1] == t[j - 1])
                dp[i][j] = dp[i - 1][j - 1] + 1;   // ký tự khớp -> nối thêm
            else
                dp[i][j] = max(dp[i - 1][j], dp[i][j - 1]); // bỏ 1 ký tự bên nào đó
    return dp[m][n];
}

int main() {
    assert(lcs("abcde", "ace") == 3);   // "ace"
    assert(lcs("abc", "def") == 0);
    assert(lcs("", "abc") == 0);
    cout << "OK\n";
}
