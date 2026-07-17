// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Longest Palindromic Substring - Chuỗi con đối xứng dài nhất (expand around center)
// Time: O(n^2) | Space: O(1)
// Ý tưởng: mỗi palindrome có 1 TÂM (1 ký tự hoặc khe giữa 2 ký tự) -> thử 2n-1 tâm,
//          từ tâm nở rộng ra 2 phía chừng nào còn đối xứng.

public class LongestPalindrome {
    static int bestL = 0, bestLen = 1;

    static String longestPalindrome(String s) {
        if (s.isEmpty()) return "";
        bestL = 0; bestLen = 1;
        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i);       // tâm 1 ký tự (palindrome độ dài lẻ)
            expand(s, i, i + 1);   // tâm khe giữa 2 ký tự (độ dài chẵn)
        }
        return s.substring(bestL, bestL + bestLen);
    }

    static void expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
        // dừng khi hết đối xứng -> đoạn đúng là (l+1 .. r-1)
        if (r - l - 1 > bestLen) { bestL = l + 1; bestLen = r - l - 1; }
    }

    public static void main(String[] args) {
        assert longestPalindrome("babad").equals("bab"); // hoặc "aba" đều đúng
        assert longestPalindrome("cbbd").equals("bb");
        assert longestPalindrome("a").equals("a");
        System.out.println("OK"); // chạy: java -ea LongestPalindrome
    }
}
