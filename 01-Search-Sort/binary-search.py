# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Binary Search - Tìm kiếm nhị phân
# Time: O(log n) | Space: O(1)
# Dấu hiệu: mảng ĐÃ SẮP XẾP + tìm vị trí/giá trị -> nghĩ ngay binary search

def binary_search(a, x):
    """Trả về index của x trong a, -1 nếu không có."""
    lo, hi = 0, len(a) - 1         # 2 biên của đoạn đang tìm
    while lo <= hi:                # còn ít nhất 1 phần tử để xét
        mid = (lo + hi) // 2       # điểm giữa
        if a[mid] == x:
            return mid             # tìm thấy
        if a[mid] < x:
            lo = mid + 1           # x nằm bên phải -> bỏ nửa trái
        else:
            hi = mid - 1           # x nằm bên trái -> bỏ nửa phải
    return -1                      # duyệt hết mà không thấy


if __name__ == "__main__":
    a = [1, 3, 5, 7, 9, 11]
    assert binary_search(a, 7) == 3
    assert binary_search(a, 1) == 0
    assert binary_search(a, 4) == -1
    print("OK")
