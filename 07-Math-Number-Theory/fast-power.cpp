// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Fast Power - Lũy thừa nhanh (a^n mod m) bằng bình phương liên tiếp
// Time: O(log n) | Space: O(1)
// Ý tưởng: a^n = (a^2)^(n/2); nếu n lẻ nhân thêm 1 lần a
// Dấu hiệu: n rất lớn (10^18) + "mod 10^9+7" -> lũy thừa nhanh
#include <bits/stdc++.h>
using namespace std;

long long power(long long a, long long n, long long mod) {
    long long res = 1;
    a %= mod;
    while (n > 0) {
        if (n & 1)                 // bit cuối = 1 -> nhân kết quả với a
            res = res * a % mod;
        a = a * a % mod;           // bình phương cơ số
        n >>= 1;                   // xét bit tiếp theo
    }
    return res;
}

int main() {
    const long long MOD = 1e9 + 7;
    assert(power(2, 10, MOD) == 1024);
    assert(power(3, 0, MOD) == 1);          // a^0 = 1
    assert(power(2, 62, MOD) == 145586002); // n lớn vẫn nhanh
    cout << "OK\n";
}
