// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Top-K với Heap - Tìm k phần tử LỚN NHẤT bằng MIN-heap kích thước k
// Time: O(n log k) | Space: O(k)
// Ý tưởng: giữ min-heap k phần tử; phần tử mới lớn hơn ĐỈNH (nhỏ nhất trong heap)
//          thì thay thế. Cuối cùng heap chứa đúng k phần tử lớn nhất.
// Dấu hiệu: "k lớn nhất/nhỏ nhất/thường gặp nhất" + n rất lớn -> heap kích thước k

import java.util.Arrays;
import java.util.PriorityQueue;

public class TopKHeap {
    static int[] topK(int[] a, int k) {
        // min-heap: đỉnh là phần tử NHỎ NHẤT trong k phần tử đang giữ
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : a) {
            pq.add(x);
            if (pq.size() > k) pq.poll(); // quá k -> loại phần tử nhỏ nhất
        }
        int[] res = new int[pq.size()];
        for (int i = res.length - 1; i >= 0; i--)
            res[i] = pq.poll();           // lấy từ nhỏ tới lớn -> điền ngược
        return res;                       // kết quả giảm dần cho dễ đọc
    }

    public static void main(String[] args) {
        assert Arrays.equals(topK(new int[]{3, 1, 5, 12, 2, 11}, 3),
                             new int[]{12, 11, 5});
        assert Arrays.equals(topK(new int[]{1, 2}, 5), new int[]{2, 1}); // k > n
        System.out.println("OK"); // chạy: java -ea TopKHeap
    }
}
