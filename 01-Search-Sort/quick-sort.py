# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Quick Sort - Sắp xếp nhanh (chia để trị)
# Time: O(n log n) trung bình, O(n^2) xấu nhất | Space: O(n) (bản dễ hiểu, không in-place)
# Ý tưởng: chọn pivot, chia mảng thành 3 phần <, ==, > pivot, đệ quy 2 phần ngoài

def quick_sort(a):
    if len(a) <= 1:
        return a                     # 0 hoặc 1 phần tử -> đã sắp xếp
    pivot = a[len(a) // 2]           # chọn pivot giữa
    left = [x for x in a if x < pivot]   # phần nhỏ hơn pivot
    mid = [x for x in a if x == pivot]   # phần bằng pivot (đã đúng chỗ)
    right = [x for x in a if x > pivot]  # phần lớn hơn pivot
    # Đệ quy sắp xếp 2 phần ngoài rồi nối lại
    return quick_sort(left) + mid + quick_sort(right)


if __name__ == "__main__":
    assert quick_sort([5, 2, 9, 1, 7, 3]) == [1, 2, 3, 5, 7, 9]
    assert quick_sort([]) == []
    print("OK")
