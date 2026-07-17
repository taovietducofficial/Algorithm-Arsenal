# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# LIS - Dãy con tăng dài nhất (Longest Increasing Subsequence)
# Time: O(n log n) | Space: O(n)
# Ý tưởng: tails[k] = phần tử KẾT THÚC NHỎ NHẤT của dãy tăng độ dài k+1.
#          Với mỗi x: tìm vị trí đầu tiên >= x trong tails để thay (binary search).
from bisect import bisect_left

def length_of_lis(a):
    tails = []                        # luôn sắp xếp tăng
    for x in a:
        i = bisect_left(tails, x)     # vị trí đầu tiên >= x
        if i == len(tails):
            tails.append(x)           # x lớn hơn tất cả -> nối dài LIS
        else:
            tails[i] = x              # thay để "kết thúc nhỏ hơn" -> dễ nối thêm
    return len(tails)                 # độ dài LIS


if __name__ == "__main__":
    assert length_of_lis([10, 9, 2, 5, 3, 7, 101, 18]) == 4  # 2,3,7,18
    assert length_of_lis([5, 4, 3]) == 1
    assert length_of_lis([]) == 0
    print("OK")
