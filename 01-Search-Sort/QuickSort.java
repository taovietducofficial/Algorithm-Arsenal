// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Quick Sort - Sắp xếp nhanh (chia để trị)
// Time: O(n log n) trung bình, O(n^2) xấu nhất | Space: O(log n) đệ quy
// Ý tưởng: chọn pivot, đưa nhỏ hơn sang trái, lớn hơn sang phải, đệ quy 2 nửa

import java.util.Arrays;

public class QuickSort {
    // Phân hoạch: đưa pivot (phần tử cuối) về đúng vị trí, trả về vị trí đó
    static int partition(int[] a, int lo, int hi) {
        int pivot = a[hi], i = lo - 1; // pivot = phần tử cuối; i = ranh giới vùng "nhỏ hơn pivot"
        for (int j = lo; j < hi; j++)  // gặp phần tử nhỏ hơn pivot -> kéo vào vùng trái
            if (a[j] < pivot) { i++; int t = a[i]; a[i] = a[j]; a[j] = t; }
        int t = a[i + 1]; a[i + 1] = a[hi]; a[hi] = t; // đặt pivot vào giữa
        return i + 1;
    }

    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;          // 0 hoặc 1 phần tử -> đã sắp xếp
        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1);       // nửa trái
        quickSort(a, p + 1, hi);       // nửa phải
    }

    public static void main(String[] args) {
        int[] a = {5, 2, 9, 1, 7, 3};
        quickSort(a, 0, a.length - 1);
        assert Arrays.equals(a, new int[]{1, 2, 3, 5, 7, 9});
        System.out.println("OK"); // chạy: java -ea QuickSort
    }
}
