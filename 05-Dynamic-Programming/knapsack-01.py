# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# 0/1 Knapsack - Cái túi: chọn đồ vật (mỗi cái 1 lần) tối đa giá trị, không quá tải trọng
# Time: O(n * W) | Space: O(W) (tối ưu 1 chiều)
# Dấu hiệu: "chọn/không chọn từng món" + ràng buộc tổng trọng lượng -> DP cái túi

def knapsack(w, v, W):
    """w = trọng lượng, v = giá trị, W = tải trọng tối đa."""
    dp = [0] * (W + 1)                   # dp[j] = giá trị lớn nhất với tải trọng j
    for i in range(len(w)):
        # Duyệt NGƯỢC để mỗi món chỉ được chọn 1 lần
        for j in range(W, w[i] - 1, -1):
            dp[j] = max(dp[j],           # không chọn món i
                        dp[j - w[i]] + v[i])  # chọn món i
    return dp[W]


if __name__ == "__main__":
    # 3 món: (w=1,v=6), (w=2,v=10), (w=3,v=12), túi W=5
    assert knapsack([1, 2, 3], [6, 10, 12], 5) == 22  # chọn món 2+3
    assert knapsack([5], [100], 4) == 0               # không nhét vừa
    print("OK")
