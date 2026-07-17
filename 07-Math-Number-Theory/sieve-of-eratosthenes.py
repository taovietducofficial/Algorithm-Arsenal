# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Sieve of Eratosthenes - Sàng nguyên tố: tìm mọi số nguyên tố <= n
# Time: O(n log log n) | Space: O(n)
# Dấu hiệu: cần kiểm tra nguyên tố NHIỀU LẦN hoặc liệt kê nguyên tố -> sàng 1 lần

def sieve(n):
    """Trả về mảng is_prime[0..n]."""
    is_prime = [True] * (n + 1)
    is_prime[0] = is_prime[1] = False       # 0, 1 không nguyên tố
    i = 2
    while i * i <= n:
        if is_prime[i]:                     # i nguyên tố -> loại mọi bội của i
            # bắt đầu từ i*i vì bội nhỏ hơn đã bị số nhỏ hơn loại rồi
            for j in range(i * i, n + 1, i):
                is_prime[j] = False
        i += 1
    return is_prime


if __name__ == "__main__":
    p = sieve(30)
    assert p[2] and p[17] and p[29]
    assert not p[1] and not p[15] and not p[27]
    assert sum(p) == 10                     # có 10 số nguyên tố <= 30
    print("OK")
