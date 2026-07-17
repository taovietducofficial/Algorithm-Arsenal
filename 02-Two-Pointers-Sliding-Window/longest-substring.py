# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Sliding Window - Chuỗi con dài nhất KHÔNG có ký tự lặp
# Time: O(n) | Space: O(k) với k = số ký tự khác nhau
# Dấu hiệu: "dài nhất/ngắn nhất" + "liên tiếp/chuỗi con" -> cửa sổ trượt

def length_of_longest_substring(s):
    last = {}                            # vị trí xuất hiện cuối của ký tự
    best = left = 0                      # left = mép trái cửa sổ
    for right, c in enumerate(s):
        # Ký tự c đã có TRONG cửa sổ -> co mép trái qua khỏi lần xuất hiện cũ
        if c in last and last[c] >= left:
            left = last[c] + 1
        last[c] = right
        best = max(best, right - left + 1)  # cập nhật độ dài tốt nhất
    return best


if __name__ == "__main__":
    assert length_of_longest_substring("abcabcbb") == 3  # "abc"
    assert length_of_longest_substring("bbbbb") == 1     # "b"
    assert length_of_longest_substring("") == 0
    print("OK")
