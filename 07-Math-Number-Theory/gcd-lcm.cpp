// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// GCD & LCM - Ước chung lớn nhất (thuật toán Euclid) & Bội chung nhỏ nhất
// Time: O(log min(a,b)) | Space: O(1)
// Công thức: gcd(a, b) = gcd(b, a mod b); lcm(a, b) = a / gcd * b
#include <bits/stdc++.h>
using namespace std;

long long gcd_(long long a, long long b) {
    while (b) {                // Euclid: thay (a,b) bằng (b, a mod b) tới khi b = 0
        a %= b;
        swap(a, b);
    }
    return a;
}

long long lcm_(long long a, long long b) {
    return a / gcd_(a, b) * b; // chia TRƯỚC nhân SAU để tránh tràn số
}

int main() {
    assert(gcd_(12, 18) == 6);
    assert(gcd_(7, 13) == 1);      // nguyên tố cùng nhau
    assert(lcm_(4, 6) == 12);
    // C++17 có sẵn: std::gcd, std::lcm trong <numeric>
    assert(gcd(12, 18) == 6);
    cout << "OK\n";
}
