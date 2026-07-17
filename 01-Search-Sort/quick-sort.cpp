// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Quick Sort - Sắp xếp nhanh (chia để trị)
// Time: O(n log n) trung bình, O(n^2) xấu nhất | Space: O(log n) đệ quy
// Ý tưởng: chọn pivot, đưa phần tử nhỏ hơn sang trái, lớn hơn sang phải, đệ quy 2 nửa
#include <bits/stdc++.h>
using namespace std;

// Phân hoạch: đưa pivot (phần tử cuối) về đúng vị trí, trả về vị trí đó
int partition(vector<int>& a, int lo, int hi) {
    int pivot = a[hi];               // chọn phần tử cuối làm pivot
    int i = lo - 1;                  // i = ranh giới vùng "nhỏ hơn pivot"
    for (int j = lo; j < hi; j++)
        if (a[j] < pivot) swap(a[++i], a[j]); // gặp phần tử nhỏ -> kéo vào vùng trái
    swap(a[i + 1], a[hi]);           // đặt pivot vào giữa 2 vùng
    return i + 1;
}

void quickSort(vector<int>& a, int lo, int hi) {
    if (lo >= hi) return;            // 0 hoặc 1 phần tử -> đã sắp xếp
    int p = partition(a, lo, hi);
    quickSort(a, lo, p - 1);         // sắp xếp nửa trái
    quickSort(a, p + 1, hi);         // sắp xếp nửa phải
}

int main() {
    vector<int> a = {5, 2, 9, 1, 7, 3};
    quickSort(a, 0, (int)a.size() - 1);
    assert((a == vector<int>{1, 2, 3, 5, 7, 9}));
    cout << "OK\n";
}
