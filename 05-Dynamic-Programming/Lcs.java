// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// LCS - Dãy con chung dài nhất (Longest Common Subsequence)
// Time: O(m * n) | Space: O(m * n)
// Công thức: dp[i][j] = LCS của s[0..i-1] và t[0..j-1]
//   s[i-1] == t[j-1]  -> dp[i][j] = dp[i-1][j-1] + 1  (khớp -> nối thêm)
//   ngược lại         -> dp[i][j] = max(dp[i-1][j], dp[i][j-1])

public class Lcs {
    static int lcs(String s, String t) {
        int m = s.length(), n = t.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                if (s.charAt(i - 1) == t.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + 1;   // ký tự khớp -> nối thêm
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]); // bỏ 1 ký tự
        return dp[m][n];
    }

    public static void main(String[] args) {
        assert lcs("abcde", "ace") == 3;   // "ace"
        assert lcs("abc", "def") == 0;
        assert lcs("", "abc") == 0;
        System.out.println("OK"); // chạy: java -ea Lcs
    }
}
