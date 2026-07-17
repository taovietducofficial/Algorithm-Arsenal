// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// KMP - Tìm chuỗi con pattern trong text, KHÔNG quay lui text
// Time: O(n + m) | Space: O(m)
// Ý tưởng: fail[i] = độ dài tiền tố = hậu tố dài nhất của pat[0..i]
//          Khi lệch, nhảy pattern về fail[j-1] thay vì quay lại đầu.

public class Kmp {
    // Trả về vị trí xuất hiện ĐẦU TIÊN của pat trong text, -1 nếu không có
    static int kmpSearch(String text, String pat) {
        int n = text.length(), m = pat.length();
        if (m == 0) return 0;

        // Bước 1: xây bảng fail (failure function)
        int[] fail = new int[m];
        for (int i = 1, j = 0; i < m; i++) {
            while (j > 0 && pat.charAt(i) != pat.charAt(j))
                j = fail[j - 1];                   // lệch -> lùi theo fail
            if (pat.charAt(i) == pat.charAt(j)) j++;
            fail[i] = j;
        }

        // Bước 2: quét text, dùng fail để không quay lui
        for (int i = 0, j = 0; i < n; i++) {
            while (j > 0 && text.charAt(i) != pat.charAt(j))
                j = fail[j - 1];                   // lệch -> lùi pattern
            if (text.charAt(i) == pat.charAt(j)) j++;
            if (j == m) return i - m + 1;          // khớp đủ m ký tự
        }
        return -1;
    }

    public static void main(String[] args) {
        assert kmpSearch("ababcabcabababd", "ababd") == 10;
        assert kmpSearch("hello", "ll") == 2;
        assert kmpSearch("abc", "xyz") == -1;
        System.out.println("OK"); // chạy: java -ea Kmp
    }
}
