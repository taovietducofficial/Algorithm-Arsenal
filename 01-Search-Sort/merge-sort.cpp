// CODE4LIFE - Series Lập Trình | Ngôn ngữ: C++
// Merge Sort - Sắp xếp trộn (chia để trị, ỔN ĐỊNH)
// Time: O(n log n) mọi trường hợp | Space: O(n)
// Ý tưởng: chia đôi mảng, sắp xếp từng nửa, trộn 2 nửa đã sắp xếp
#include <bits/stdc++.h>
using namespace std;

// Trộn 2 đoạn đã sắp xếp a[lo..mid] và a[mid+1..hi]
void merge(vector<int>& a, int lo, int mid, int hi) {
    vector<int> tmp;
    int i = lo, j = mid + 1;
    while (i <= mid && j <= hi)          // lấy phần tử nhỏ hơn từ 2 đoạn
        tmp.push_back(a[i] <= a[j] ? a[i++] : a[j++]);
    while (i <= mid) tmp.push_back(a[i++]); // phần còn lại đoạn trái
    while (j <= hi) tmp.push_back(a[j++]);  // phần còn lại đoạn phải
    copy(tmp.begin(), tmp.end(), a.begin() + lo);
}

void mergeSort(vector<int>& a, int lo, int hi) {
    if (lo >= hi) return;                // 1 phần tử -> đã sắp xếp
    int mid = (lo + hi) / 2;
    mergeSort(a, lo, mid);               // sắp xếp nửa trái
    mergeSort(a, mid + 1, hi);           // sắp xếp nửa phải
    merge(a, lo, mid, hi);               // trộn lại
}

int main() {
    vector<int> a = {5, 2, 9, 1, 7, 3};
    mergeSort(a, 0, (int)a.size() - 1);
    assert((a == vector<int>{1, 2, 3, 5, 7, 9}));
    cout << "OK\n";
}
