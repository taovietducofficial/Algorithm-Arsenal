// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// LIS - Dãy con tăng dài nhất (Longest Increasing Subsequence)
// Time: O(n log n) | Space: O(n)
// Ý tưởng: tails[k] = phần tử KẾT THÚC NHỎ NHẤT của dãy tăng độ dài k+1.
//          Với mỗi x: tìm vị trí đầu tiên >= x trong tails để thay (binary search).

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lis {
    static int lengthOfLIS(int[] a) {
        List<Integer> tails = new ArrayList<>(); // luôn sắp xếp tăng
        for (int x : a) {
            int i = Collections.binarySearch(tails, x);
            if (i < 0) i = -(i + 1);             // vị trí chèn = vị trí đầu tiên >= x
            if (i == tails.size()) tails.add(x); // x lớn hơn tất cả -> nối dài LIS
            else tails.set(i, x);                // thay để "kết thúc nhỏ hơn"
        }
        return tails.size();                     // độ dài LIS
    }

    public static void main(String[] args) {
        assert lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}) == 4; // 2,3,7,18
        assert lengthOfLIS(new int[]{5, 4, 3}) == 1;
        assert lengthOfLIS(new int[]{}) == 0;
        System.out.println("OK"); // chạy: java -ea Lis
    }
}
