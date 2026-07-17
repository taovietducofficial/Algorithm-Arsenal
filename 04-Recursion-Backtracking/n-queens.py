# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# N-Queens - Đếm số cách đặt n hậu lên bàn cờ n x n không ăn nhau
# Time: O(n!) | Space: O(n)
# Ý tưởng: đặt hậu từng HÀNG, đánh dấu cột + 2 đường chéo đã bị chiếm

def total_n_queens(n):
    col, d1, d2 = set(), set(), set()   # cột, chéo chính (r-c), chéo phụ (r+c)

    def solve(row):
        if row == n:
            return 1                    # đặt xong n hàng -> 1 cách hợp lệ
        cnt = 0
        for c in range(n):
            if c in col or (row - c) in d1 or (row + c) in d2:
                continue                # ô bị hậu khác chiếu -> bỏ
            col.add(c); d1.add(row - c); d2.add(row + c)     # ĐẶT hậu
            cnt += solve(row + 1)
            col.remove(c); d1.remove(row - c); d2.remove(row + c)  # GỠ (quay lui)
        return cnt

    return solve(0)


if __name__ == "__main__":
    assert total_n_queens(4) == 2
    assert total_n_queens(8) == 92      # kết quả kinh điển
    print("OK")
