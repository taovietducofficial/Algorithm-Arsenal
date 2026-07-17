// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// N-Queens - Đếm số cách đặt n hậu lên bàn cờ n x n không ăn nhau
// Time: O(n!) | Space: O(n)
// Ý tưởng: đặt hậu từng HÀNG, đánh dấu cột + 2 đường chéo đã bị chiếm

public class NQueens {
    static boolean[] col, d1, d2; // cột, chéo chính (r-c+n), chéo phụ (r+c)

    static int totalNQueens(int n) {
        col = new boolean[n];
        d1 = new boolean[2 * n + 1];
        d2 = new boolean[2 * n + 1];
        return solve(0, n);
    }

    static int solve(int row, int n) {
        if (row == n) return 1;            // đặt xong n hàng -> 1 cách hợp lệ
        int cnt = 0;
        for (int c = 0; c < n; c++) {
            if (col[c] || d1[row - c + n] || d2[row + c]) continue; // bị chiếm
            col[c] = d1[row - c + n] = d2[row + c] = true;   // ĐẶT hậu
            cnt += solve(row + 1, n);
            col[c] = d1[row - c + n] = d2[row + c] = false;  // GỠ hậu (quay lui)
        }
        return cnt;
    }

    public static void main(String[] args) {
        assert totalNQueens(4) == 2;
        assert totalNQueens(8) == 92;      // kết quả kinh điển
        System.out.println("OK"); // chạy: java -ea NQueens
    }
}
