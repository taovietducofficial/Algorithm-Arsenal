// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Prefix Sum - Mảng cộng dồn, trả lời truy vấn tổng đoạn [l..r] trong O(1)
// Build: O(n) | Query: O(1) | Space: O(n)
// Dấu hiệu: NHIỀU truy vấn "tổng đoạn con" trên mảng KHÔNG đổi -> prefix sum

public class PrefixSum {
    static long[] pre;

    // pre[i] = tổng a[0..i-1], pre[0] = 0
    static void build(int[] a) {
        pre = new long[a.length + 1];
        for (int i = 0; i < a.length; i++)
            pre[i + 1] = pre[i] + a[i];
    }

    // Tổng đoạn [l..r] (0-indexed) = pre[r+1] - pre[l]
    static long rangeSum(int l, int r) {
        return pre[r + 1] - pre[l];
    }

    public static void main(String[] args) {
        build(new int[]{2, 4, 1, 3, 5});
        assert rangeSum(1, 3) == 8;   // 4 + 1 + 3
        assert rangeSum(0, 4) == 15;  // toàn mảng
        assert rangeSum(2, 2) == 1;   // 1 phần tử
        System.out.println("OK"); // chạy: java -ea PrefixSum
    }
}
