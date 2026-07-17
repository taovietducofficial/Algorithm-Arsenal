// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// 0/1 Knapsack - Cái túi: chọn đồ vật (mỗi cái 1 lần) tối đa giá trị, không quá tải trọng
// Time: O(n * W) | Space: O(W) (tối ưu 1 chiều)
// Dấu hiệu: "chọn/không chọn từng món" + ràng buộc tổng trọng lượng -> DP cái túi

public class Knapsack01 {
    // w[i] = trọng lượng, v[i] = giá trị, W = tải trọng tối đa
    static int knapsack(int[] w, int[] v, int W) {
        int[] dp = new int[W + 1];    // dp[j] = giá trị lớn nhất với tải trọng j
        for (int i = 0; i < w.length; i++)
            // Duyệt NGƯỢC để mỗi món chỉ được chọn 1 lần
            for (int j = W; j >= w[i]; j--)
                dp[j] = Math.max(dp[j],                // không chọn món i
                                 dp[j - w[i]] + v[i]); // chọn món i
        return dp[W];
    }

    public static void main(String[] args) {
        // 3 món: (w=1,v=6), (w=2,v=10), (w=3,v=12), túi W=5
        assert knapsack(new int[]{1, 2, 3}, new int[]{6, 10, 12}, 5) == 22;
        assert knapsack(new int[]{5}, new int[]{100}, 4) == 0; // không nhét vừa
        System.out.println("OK"); // chạy: java -ea Knapsack01
    }
}
