# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# KMP - Tìm chuỗi con pattern trong text, KHÔNG quay lui text
# Time: O(n + m) | Space: O(m)
# Ý tưởng: fail[i] = độ dài tiền tố = hậu tố dài nhất của pat[0..i]
#          Khi lệch, nhảy pattern về fail[j-1] thay vì quay lại đầu.
# ponytail: thi thật Python cứ dùng text.find(pat) - cũng rất nhanh

def kmp_search(text, pat):
    """Trả về vị trí xuất hiện ĐẦU TIÊN của pat trong text, -1 nếu không có."""
    n, m = len(text), len(pat)
    if m == 0:
        return 0

    # Bước 1: xây bảng fail (failure function)
    fail = [0] * m
    j = 0
    for i in range(1, m):
        while j > 0 and pat[i] != pat[j]:
            j = fail[j - 1]              # lệch -> lùi theo fail
        if pat[i] == pat[j]:
            j += 1
        fail[i] = j

    # Bước 2: quét text, dùng fail để không quay lui
    j = 0
    for i in range(n):
        while j > 0 and text[i] != pat[j]:
            j = fail[j - 1]              # lệch -> lùi pattern
        if text[i] == pat[j]:
            j += 1
        if j == m:
            return i - m + 1             # khớp đủ m ký tự -> tìm thấy
    return -1


if __name__ == "__main__":
    assert kmp_search("ababcabcabababd", "ababd") == 10
    assert kmp_search("hello", "ll") == 2
    assert kmp_search("abc", "xyz") == -1
    print("OK")
