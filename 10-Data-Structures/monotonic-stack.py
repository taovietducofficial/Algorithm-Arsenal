# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Monotonic Stack - Next Greater Element: với mỗi phần tử, tìm phần tử LỚN HƠN gần nhất bên phải
# Time: O(n) (mỗi phần tử vào/ra stack đúng 1 lần) | Space: O(n)
# Dấu hiệu: "phần tử lớn hơn/nhỏ hơn GẦN NHẤT bên trái/phải" -> stack đơn điệu

def next_greater(a):
    """Trả về res[i] = giá trị lớn hơn gần nhất bên phải a[i], -1 nếu không có."""
    res = [-1] * len(a)
    st = []                              # lưu INDEX, giá trị giảm dần từ đáy lên
    for i, x in enumerate(a):
        # x lớn hơn đỉnh stack -> x chính là "next greater" của các đỉnh đó
        while st and x > a[st[-1]]:
            res[st.pop()] = x
        st.append(i)                     # chờ phần tử lớn hơn sau này
    return res


if __name__ == "__main__":
    assert next_greater([2, 1, 2, 4, 3]) == [4, 2, 4, -1, -1]
    assert next_greater([5, 4, 3]) == [-1, -1, -1]
    print("OK")
