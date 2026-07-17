// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Subarray Sum Equals K - Đếm số đoạn con có tổng = k (prefix sum + hash map)
// Time: O(n) | Space: O(n)
// Ý tưởng: tổng đoạn [i..j] = pre[j] - pre[i-1] = k  <=>  pre[i-1] = pre[j] - k
//          -> vừa duyệt vừa đếm xem prefix (pre[j] - k) đã xuất hiện bao nhiêu lần

import java.util.HashMap;
import java.util.Map;

public class SubarraySumK {
    static int subarraySumK(int[] a, int k) {
        Map<Long, Integer> cnt = new HashMap<>(); // số lần mỗi prefix sum xuất hiện
        cnt.put(0L, 1);                           // prefix rỗng (tổng 0): 1 lần
        long pre = 0;
        int ans = 0;
        for (int x : a) {
            pre += x;                             // prefix sum tới phần tử hiện tại
            ans += cnt.getOrDefault(pre - k, 0);  // số điểm bắt đầu hợp lệ
            cnt.merge(pre, 1, Integer::sum);      // ghi nhận prefix hiện tại
        }
        return ans;
    }

    public static void main(String[] args) {
        assert subarraySumK(new int[]{1, 1, 1}, 2) == 2;      // [1,1] và [1,1]
        assert subarraySumK(new int[]{1, 2, 3}, 3) == 2;      // [1,2] và [3]
        assert subarraySumK(new int[]{1, -1, 1, -1}, 0) == 4; // cả với số âm
        System.out.println("OK"); // chạy: java -ea SubarraySumK
    }
}
