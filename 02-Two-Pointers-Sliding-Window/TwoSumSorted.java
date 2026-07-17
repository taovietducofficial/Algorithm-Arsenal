// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Two Pointers - Tìm cặp số có tổng = target trong mảng ĐÃ SẮP XẾP
// Time: O(n) | Space: O(1)
// Dấu hiệu: mảng sắp xếp + tìm CẶP thỏa điều kiện -> 2 con trỏ từ 2 đầu

import java.util.Arrays;

public class TwoSumSorted {
    // Trả về cặp chỉ số {i, j}, hoặc {-1, -1} nếu không có
    static int[] twoSum(int[] a, int target) {
        int l = 0, r = a.length - 1;      // 2 con trỏ từ 2 đầu
        while (l < r) {                   // dừng khi 2 con trỏ gặp nhau
            int sum = a[l] + a[r];        // tổng của cặp đang xét
            if (sum == target) return new int[]{l, r};
            if (sum < target) l++;        // tổng nhỏ quá -> tăng đầu trái
            else r--;                     // tổng lớn quá -> giảm đầu phải
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 4, 6, 10};
        assert Arrays.equals(twoSum(a, 8), new int[]{1, 3});   // 2 + 6 = 8
        assert Arrays.equals(twoSum(a, 100), new int[]{-1, -1});
        System.out.println("OK"); // chạy: java -ea TwoSumSorted
    }
}
