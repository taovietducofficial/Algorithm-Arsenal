# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Permutations - Sinh tất cả hoán vị (quay lui)
# Time: O(n * n!) | Space: O(n) cho đệ quy
# Dấu hiệu: "liệt kê tất cả cách sắp xếp/chọn" -> backtracking
# ponytail: thi thật có thể dùng luôn itertools.permutations

def permute(nums):
    res, cur = [], []
    used = [False] * len(nums)

    def backtrack():
        if len(cur) == len(nums):     # đủ n phần tử -> ghi nhận 1 hoán vị
            res.append(cur[:])
            return
        for i in range(len(nums)):
            if used[i]:
                continue              # đã dùng -> bỏ qua
            used[i] = True            # CHỌN
            cur.append(nums[i])
            backtrack()
            cur.pop()                 # HỦY CHỌN (quay lui)
            used[i] = False

    backtrack()
    return res


if __name__ == "__main__":
    res = permute([1, 2, 3])
    assert len(res) == 6              # 3! = 6 hoán vị
    assert res[0] == [1, 2, 3]
    assert res[5] == [3, 2, 1]
    print("OK")
