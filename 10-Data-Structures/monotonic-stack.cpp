// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Monotonic Stack - Next Greater Element: với mỗi phần tử, tìm phần tử LỚN HƠN gần nhất bên phải
// Time: O(n) (mỗi phần tử vào/ra stack đúng 1 lần) | Space: O(n)
// Dấu hiệu: "phần tử lớn hơn/nhỏ hơn GẦN NHẤT bên trái/phải" -> stack đơn điệu
#include <bits/stdc++.h>
using namespace std;

// Trả về res[i] = giá trị lớn hơn gần nhất bên phải a[i], -1 nếu không có
vector<int> nextGreater(const vector<int>& a) {
    int n = a.size();
    vector<int> res(n, -1);
    stack<int> st;                        // lưu INDEX, giá trị giảm dần từ đáy lên
    for (int i = 0; i < n; i++) {
        // a[i] lớn hơn đỉnh stack -> a[i] chính là "next greater" của các đỉnh đó
        while (!st.empty() && a[i] > a[st.top()]) {
            res[st.top()] = a[i];
            st.pop();
        }
        st.push(i);                       // chờ phần tử lớn hơn sau này
    }
    return res;
}

int main() {
    assert((nextGreater({2, 1, 2, 4, 3}) == vector<int>{4, 2, 4, -1, -1}));
    assert((nextGreater({5, 4, 3}) == vector<int>{-1, -1, -1}));
    cout << "OK\n";
}
