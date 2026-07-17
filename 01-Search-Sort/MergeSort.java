// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Merge Sort - Sắp xếp trộn (chia để trị, ỔN ĐỊNH)
// Time: O(n log n) mọi trường hợp | Space: O(n)
// Ý tưởng: chia đôi mảng, sắp xếp từng nửa, trộn 2 nửa đã sắp xếp

import java.util.Arrays;

public class MergeSort {
    // Trộn 2 đoạn đã sắp xếp a[lo..mid] và a[mid+1..hi]
    static void merge(int[] a, int lo, int mid, int hi) {
        int[] tmp = new int[hi - lo + 1];
        int i = lo, j = mid + 1, k = 0;
        while (i <= mid && j <= hi)            // lấy phần tử nhỏ hơn từ 2 đoạn
            tmp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++];
        while (i <= mid) tmp[k++] = a[i++];    // phần còn lại đoạn trái
        while (j <= hi) tmp[k++] = a[j++];     // phần còn lại đoạn phải
        System.arraycopy(tmp, 0, a, lo, tmp.length);
    }

    static void mergeSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;                  // 1 phần tử -> đã sắp xếp
        int mid = (lo + hi) / 2;
        mergeSort(a, lo, mid);                 // nửa trái
        mergeSort(a, mid + 1, hi);             // nửa phải
        merge(a, lo, mid, hi);                 // trộn lại
    }

    public static void main(String[] args) {
        int[] a = {5, 2, 9, 1, 7, 3};
        mergeSort(a, 0, a.length - 1);
        assert Arrays.equals(a, new int[]{1, 2, 3, 5, 7, 9});
        System.out.println("OK"); // chạy: java -ea MergeSort
    }
}
