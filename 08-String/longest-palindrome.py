# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Longest Palindromic Substring - Chuỗi con đối xứng dài nhất (expand around center)
# Time: O(n^2) | Space: O(1)
# Ý tưởng: mỗi palindrome có 1 TÂM (1 ký tự hoặc khe giữa 2 ký tự) -> thử 2n-1 tâm,
#          từ tâm nở rộng ra 2 phía chừng nào còn đối xứng.

def longest_palindrome(s):
    if not s:
        return ""
    best = s[0]

    def expand(l, r):
        # nở rộng chừng nào còn đối xứng
        while l >= 0 and r < len(s) and s[l] == s[r]:
            l -= 1
            r += 1
        return s[l + 1:r]        # dừng khi hết đối xứng -> đoạn đúng là (l+1..r-1)

    for i in range(len(s)):
        for cand in (expand(i, i),       # tâm 1 ký tự (độ dài lẻ)
                     expand(i, i + 1)):  # tâm khe giữa 2 ký tự (độ dài chẵn)
            if len(cand) > len(best):
                best = cand
    return best


if __name__ == "__main__":
    assert longest_palindrome("babad") == "bab"  # hoặc "aba" đều đúng
    assert longest_palindrome("cbbd") == "bb"
    assert longest_palindrome("a") == "a"
    print("OK")
