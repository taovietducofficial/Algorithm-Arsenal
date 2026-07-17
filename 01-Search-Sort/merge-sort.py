# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Merge Sort - Sắp xếp trộn (chia để trị, ỔN ĐỊNH)
# Time: O(n log n) mọi trường hợp | Space: O(n)
# Ý tưởng: chia đôi mảng, sắp xếp từng nửa, trộn 2 nửa đã sắp xếp

def merge_sort(a):
    if len(a) <= 1:
        return a                         # 1 phần tử -> đã sắp xếp
    mid = len(a) // 2                    # chia đôi mảng
    left = merge_sort(a[:mid])           # sắp xếp nửa trái
    right = merge_sort(a[mid:])          # sắp xếp nửa phải
    # Trộn 2 nửa đã sắp xếp
    res, i, j = [], 0, 0
    while i < len(left) and j < len(right):
        if left[i] <= right[j]:          # lấy phần tử nhỏ hơn
            res.append(left[i]); i += 1
        else:
            res.append(right[j]); j += 1
    return res + left[i:] + right[j:]    # nối phần còn dư


if __name__ == "__main__":
    assert merge_sort([5, 2, 9, 1, 7, 3]) == [1, 2, 3, 5, 7, 9]
    assert merge_sort([]) == []
    print("OK")
