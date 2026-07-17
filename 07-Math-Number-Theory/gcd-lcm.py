# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# GCD & LCM - Ước chung lớn nhất (thuật toán Euclid) & Bội chung nhỏ nhất
# Time: O(log min(a,b)) | Space: O(1)
# Công thức: gcd(a, b) = gcd(b, a mod b); lcm(a, b) = a // gcd * b
import math

def gcd(a, b):
    while b:                   # Euclid: thay (a,b) bằng (b, a mod b) tới khi b = 0
        a, b = b, a % b
    return a

def lcm(a, b):
    return a // gcd(a, b) * b  # chia TRƯỚC nhân SAU để tránh số quá lớn


if __name__ == "__main__":
    assert gcd(12, 18) == 6
    assert gcd(7, 13) == 1         # nguyên tố cùng nhau
    assert lcm(4, 6) == 12
    # Python có sẵn: math.gcd, math.lcm
    assert math.gcd(12, 18) == 6
    print("OK")
