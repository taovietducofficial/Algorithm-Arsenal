// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Monotonic Stack - Next Greater Element: với mỗi phần tử, tìm phần tử LỚN HƠN gần nhất bên phải
// Time: O(n) (mỗi phần tử vào/ra stack đúng 1 lần) | Space: O(n)
// Dấu hiệu: "phần tử lớn hơn/nhỏ hơn GẦN NHẤT bên trái/phải" -> stack đơn điệu

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MonotonicStack {
    // Trả về res[i] = giá trị lớn hơn gần nhất bên phải a[i], -1 nếu không có
    static int[] nextGreater(int[] a) {
        int[] res = new int[a.length];
        Arrays.fill(res, -1);
        Deque<Integer> st = new ArrayDeque<>(); // lưu INDEX, giá trị giảm dần
        for (int i = 0; i < a.length; i++) {
            // a[i] lớn hơn đỉnh stack -> a[i] là "next greater" của các đỉnh đó
            while (!st.isEmpty() && a[i] > a[st.peek()])
                res[st.pop()] = a[i];
            st.push(i);                         // chờ phần tử lớn hơn sau này
        }
        return res;
    }

    public static void main(String[] args) {
        assert Arrays.equals(nextGreater(new int[]{2, 1, 2, 4, 3}),
                             new int[]{4, 2, 4, -1, -1});
        assert Arrays.equals(nextGreater(new int[]{5, 4, 3}),
                             new int[]{-1, -1, -1});
        System.out.println("OK"); // chạy: java -ea MonotonicStack
    }
}
