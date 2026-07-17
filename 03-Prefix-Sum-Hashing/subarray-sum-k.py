# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Subarray Sum Equals K - Đếm số đoạn con có tổng = k (prefix sum + hash map)
# Time: O(n) | Space: O(n)
# Ý tưởng: tổng đoạn [i..j] = pre[j] - pre[i-1] = k  <=>  pre[i-1] = pre[j] - k
#          -> vừa duyệt vừa đếm xem prefix (pre[j] - k) đã xuất hiện bao nhiêu lần
from collections import defaultdict

def subarray_sum_k(a, k):
    cnt = defaultdict(int)          # đếm số lần mỗi prefix sum xuất hiện
    cnt[0] = 1                      # prefix rỗng (tổng 0) xuất hiện 1 lần
    pre = ans = 0
    for x in a:
        pre += x                    # prefix sum tới phần tử hiện tại
        ans += cnt[pre - k]         # số điểm bắt đầu hợp lệ
        cnt[pre] += 1               # ghi nhận prefix hiện tại
    return ans


if __name__ == "__main__":
    assert subarray_sum_k([1, 1, 1], 2) == 2       # [1,1] và [1,1]
    assert subarray_sum_k([1, 2, 3], 3) == 2       # [1,2] và [3]
    assert subarray_sum_k([1, -1, 1, -1], 0) == 4  # hoạt động cả với số âm
    print("OK")
