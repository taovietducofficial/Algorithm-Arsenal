// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// GCD & LCM - Ước chung lớn nhất (thuật toán Euclid) & Bội chung nhỏ nhất
// Time: O(log min(a,b)) | Space: O(1)
// Công thức: gcd(a, b) = gcd(b, a mod b); lcm(a, b) = a / gcd * b

public class GcdLcm {
    static long gcd(long a, long b) {
        while (b != 0) {           // Euclid: (a,b) -> (b, a mod b) tới khi b = 0
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    static long lcm(long a, long b) {
        return a / gcd(a, b) * b;  // chia TRƯỚC nhân SAU để tránh tràn số
    }

    public static void main(String[] args) {
        assert gcd(12, 18) == 6;
        assert gcd(7, 13) == 1;    // nguyên tố cùng nhau
        assert lcm(4, 6) == 12;
        System.out.println("OK"); // chạy: java -ea GcdLcm
    }
}
