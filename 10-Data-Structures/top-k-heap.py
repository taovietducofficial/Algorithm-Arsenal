# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Top-K với Heap - Tìm k phần tử LỚN NHẤT bằng MIN-heap kích thước k
# Time: O(n log k) | Space: O(k)
# Ý tưởng: giữ min-heap k phần tử; phần tử mới lớn hơn ĐỈNH (nhỏ nhất trong heap)
#          thì thay thế. Cuối cùng heap chứa đúng k phần tử lớn nhất.
# Dấu hiệu: "k lớn nhất/nhỏ nhất/thường gặp nhất" + n rất lớn -> heap kích thước k
import heapq

def top_k(a, k):
    heap = []                            # min-heap: đỉnh là nhỏ nhất trong k đang giữ
    for x in a:
        heapq.heappush(heap, x)
        if len(heap) > k:
            heapq.heappop(heap)          # quá k -> loại phần tử nhỏ nhất
    return sorted(heap, reverse=True)    # trả về giảm dần cho dễ đọc


if __name__ == "__main__":
    assert top_k([3, 1, 5, 12, 2, 11], 3) == [12, 11, 5]
    assert top_k([1, 2], 5) == [2, 1]    # k > n vẫn ổn
    # Python có sẵn: heapq.nlargest(k, a) làm đúng việc này
    assert heapq.nlargest(3, [3, 1, 5, 12, 2, 11]) == [12, 11, 5]
    print("OK")
