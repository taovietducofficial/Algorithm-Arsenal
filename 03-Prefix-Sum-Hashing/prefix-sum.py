# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Prefix Sum - Mảng cộng dồn, trả lời truy vấn tổng đoạn [l..r] trong O(1)
# Build: O(n) | Query: O(1) | Space: O(n)
# Dấu hiệu: NHIỀU truy vấn "tổng đoạn con" trên mảng KHÔNG đổi -> prefix sum
from itertools import accumulate

a = [2, 4, 1, 3, 5]

# pre[i] = tổng a[0..i-1], pre[0] = 0
pre = [0] + list(accumulate(a))

def range_sum(l, r):
    """Tổng đoạn [l..r] (0-indexed) = pre[r+1] - pre[l]."""
    return pre[r + 1] - pre[l]

if __name__ == "__main__":
    assert range_sum(1, 3) == 8    # 4 + 1 + 3
    assert range_sum(0, 4) == 15   # toàn mảng
    assert range_sum(2, 2) == 1    # 1 phần tử
    print("OK")
