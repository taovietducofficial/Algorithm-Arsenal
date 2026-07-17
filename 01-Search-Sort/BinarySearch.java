// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Binary Search - Tìm kiếm nhị phân
// Time: O(log n) | Space: O(1)
// Dấu hiệu: mảng ĐÃ SẮP XẾP + tìm vị trí/giá trị -> nghĩ ngay binary search

public class BinarySearch {
    // Trả về index của x trong a, -1 nếu không có
    static int binarySearch(int[] a, int x) {
        int lo = 0, hi = a.length - 1;    // 2 biên của đoạn đang tìm
        while (lo <= hi) {                // còn ít nhất 1 phần tử để xét
            int mid = lo + (hi - lo) / 2; // điểm giữa (tránh tràn số so với (lo+hi)/2)
            if (a[mid] == x) return mid;  // tìm thấy
            if (a[mid] < x) lo = mid + 1; // x bên phải -> bỏ nửa trái
            else hi = mid - 1;            // x bên trái -> bỏ nửa phải
        }
        return -1;                        // duyệt hết mà không thấy
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9, 11};
        assert binarySearch(a, 7) == 3;
        assert binarySearch(a, 1) == 0;
        assert binarySearch(a, 4) == -1;
        System.out.println("OK"); // chạy: java -ea BinarySearch
    }
}
