// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Sliding Window - Chuỗi con dài nhất KHÔNG có ký tự lặp
// Time: O(n) | Space: O(k) với k = số ký tự khác nhau
// Dấu hiệu: "dài nhất/ngắn nhất" + "liên tiếp/chuỗi con" -> cửa sổ trượt

import java.util.HashMap;
import java.util.Map;

public class LongestSubstring {
    static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> last = new HashMap<>(); // vị trí cuối của ký tự
        int best = 0, left = 0;                         // left = mép trái cửa sổ
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // Ký tự c đã có TRONG cửa sổ -> co mép trái qua khỏi vị trí cũ
            if (last.containsKey(c) && last.get(c) >= left)
                left = last.get(c) + 1;
            last.put(c, right);
            best = Math.max(best, right - left + 1);    // cập nhật độ dài tốt nhất
        }
        return best;
    }

    public static void main(String[] args) {
        assert lengthOfLongestSubstring("abcabcbb") == 3; // "abc"
        assert lengthOfLongestSubstring("bbbbb") == 1;    // "b"
        assert lengthOfLongestSubstring("") == 0;
        System.out.println("OK"); // chạy: java -ea LongestSubstring
    }
}
