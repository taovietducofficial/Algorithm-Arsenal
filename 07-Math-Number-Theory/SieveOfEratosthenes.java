// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Sieve of Eratosthenes - Sàng nguyên tố: tìm mọi số nguyên tố <= n
// Time: O(n log log n) | Space: O(n)
// Dấu hiệu: cần kiểm tra nguyên tố NHIỀU LẦN hoặc liệt kê nguyên tố -> sàng 1 lần

public class SieveOfEratosthenes {
    // Trả về mảng isPrime[0..n]
    static boolean[] sieve(int n) {
        boolean[] isPrime = new boolean[n + 1];
        java.util.Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;          // 0, 1 không nguyên tố
        for (int i = 2; (long) i * i <= n; i++)
            if (isPrime[i])                        // i nguyên tố -> loại mọi bội
                for (int j = i * i; j <= n; j += i) // từ i*i (bội nhỏ đã bị loại)
                    isPrime[j] = false;
        return isPrime;
    }

    public static void main(String[] args) {
        boolean[] p = sieve(30);
        assert p[2] && p[17] && p[29];
        assert !p[1] && !p[15] && !p[27];
        int cnt = 0;
        for (boolean b : p) if (b) cnt++;
        assert cnt == 10;                          // 10 số nguyên tố <= 30
        System.out.println("OK"); // chạy: java -ea SieveOfEratosthenes
    }
}
