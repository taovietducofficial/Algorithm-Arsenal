// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Sieve of Eratosthenes - Sàng nguyên tố: tìm mọi số nguyên tố <= n
// Time: O(n log log n) | Space: O(n)
// Dấu hiệu: cần kiểm tra nguyên tố NHIỀU LẦN hoặc liệt kê nguyên tố -> sàng 1 lần
#include <bits/stdc++.h>
using namespace std;

// Trả về mảng isPrime[0..n]
vector<bool> sieve(int n) {
    vector<bool> isPrime(n + 1, true);
    isPrime[0] = isPrime[1] = false;         // 0, 1 không nguyên tố
    for (int i = 2; (long long)i * i <= n; i++)
        if (isPrime[i])                       // i nguyên tố -> loại mọi bội của i
            for (int j = i * i; j <= n; j += i) // bắt đầu từ i*i (bội nhỏ hơn đã bị loại)
                isPrime[j] = false;
    return isPrime;
}

int main() {
    auto p = sieve(30);
    assert(p[2] && p[17] && p[29]);
    assert(!p[1] && !p[15] && !p[27]);
    assert(count(p.begin(), p.end(), true) == 10); // có 10 số nguyên tố <= 30
    cout << "OK\n";
}
