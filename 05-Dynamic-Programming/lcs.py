# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# LCS - Dãy con chung dài nhất (Longest Common Subsequence)
# Time: O(m * n) | Space: O(m * n)
# Công thức: dp[i][j] = LCS của s[:i] và t[:j]
#   s[i-1] == t[j-1]  -> dp[i][j] = dp[i-1][j-1] + 1  (khớp -> nối thêm)
#   ngược lại         -> dp[i][j] = max(dp[i-1][j], dp[i][j-1])

def lcs(s, t):
    m, n = len(s), len(t)
    dp = [[0] * (n + 1) for _ in range(m + 1)]
    for i in range(1, m + 1):
        for j in range(1, n + 1):
            if s[i - 1] == t[j - 1]:
                dp[i][j] = dp[i - 1][j - 1] + 1   # ký tự khớp -> nối thêm
            else:
                dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])  # bỏ 1 ký tự
    return dp[m][n]


if __name__ == "__main__":
    assert lcs("abcde", "ace") == 3   # "ace"
    assert lcs("abc", "def") == 0
    assert lcs("", "abc") == 0
    print("OK")
