// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Permutations - Sinh tất cả hoán vị (quay lui)
// Time: O(n * n!) | Space: O(n) cho đệ quy + mảng đánh dấu
// Dấu hiệu: "liệt kê tất cả cách sắp xếp/chọn" -> backtracking

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), new boolean[nums.length], res);
        return res;
    }

    static void backtrack(int[] nums, List<Integer> cur, boolean[] used,
                          List<List<Integer>> res) {
        if (cur.size() == nums.length) {   // đủ n phần tử -> ghi nhận 1 hoán vị
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;         // đã dùng -> bỏ qua
            used[i] = true;                // CHỌN
            cur.add(nums[i]);
            backtrack(nums, cur, used, res);
            cur.remove(cur.size() - 1);    // HỦY CHỌN (quay lui)
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> res = permute(new int[]{1, 2, 3});
        assert res.size() == 6;            // 3! = 6 hoán vị
        assert res.get(0).equals(List.of(1, 2, 3));
        assert res.get(5).equals(List.of(3, 2, 1));
        System.out.println("OK"); // chạy: java -ea Permutations
    }
}
