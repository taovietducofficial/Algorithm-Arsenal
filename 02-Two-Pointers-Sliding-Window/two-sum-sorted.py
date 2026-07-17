# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Two Pointers - Tìm cặp số có tổng = target trong mảng ĐÃ SẮP XẾP
# Time: O(n) | Space: O(1)
# Dấu hiệu: mảng sắp xếp + tìm CẶP thỏa điều kiện -> 2 con trỏ từ 2 đầu

def two_sum(a, target):
    """Trả về cặp chỉ số (i, j), hoặc (-1, -1) nếu không có."""
    l, r = 0, len(a) - 1              # 2 con trỏ từ 2 đầu
    while l < r:                      # dừng khi 2 con trỏ gặp nhau
        s = a[l] + a[r]               # tổng của cặp đang xét
        if s == target:
            return (l, r)
        if s < target:
            l += 1                    # tổng nhỏ quá -> tăng đầu trái
        else:
            r -= 1                    # tổng lớn quá -> giảm đầu phải
    return (-1, -1)


if __name__ == "__main__":
    a = [1, 2, 4, 6, 10]
    assert two_sum(a, 8) == (1, 3)    # 2 + 6 = 8
    assert two_sum(a, 100) == (-1, -1)
    print("OK")
