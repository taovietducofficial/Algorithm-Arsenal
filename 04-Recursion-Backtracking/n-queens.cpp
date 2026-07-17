// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// N-Queens - Đếm số cách đặt n hậu lên bàn cờ n x n không ăn nhau
// Time: O(n!) | Space: O(n)
// Ý tưởng: đặt hậu từng HÀNG, đánh dấu cột + 2 đường chéo đã bị chiếm
#include <bits/stdc++.h>
using namespace std;

int solve(int row, int n, vector<bool>& col, vector<bool>& d1, vector<bool>& d2) {
    if (row == n) return 1;               // đặt xong n hàng -> 1 cách hợp lệ
    int cnt = 0;
    for (int c = 0; c < n; c++) {
        // (row - c + n) = chéo chính, (row + c) = chéo phụ
        if (col[c] || d1[row - c + n] || d2[row + c]) continue; // bị chiếm
        col[c] = d1[row - c + n] = d2[row + c] = true;   // ĐẶT hậu
        cnt += solve(row + 1, n, col, d1, d2);
        col[c] = d1[row - c + n] = d2[row + c] = false;  // GỠ hậu (quay lui)
    }
    return cnt;
}

int totalNQueens(int n) {
    vector<bool> col(n, false), d1(2 * n + 1, false), d2(2 * n + 1, false);
    return solve(0, n, col, d1, d2);
}

int main() {
    assert(totalNQueens(4) == 2);
    assert(totalNQueens(8) == 92);   // kết quả kinh điển
    cout << "OK\n";
}
