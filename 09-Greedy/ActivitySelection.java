// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Activity Selection - Chọn nhiều hoạt động nhất không trùng giờ (tham lam)
// Time: O(n log n) do sắp xếp | Space: O(1)
// Tham lam: LUÔN chọn hoạt động KẾT THÚC SỚM NHẤT -> chừa nhiều thời gian nhất
// Dấu hiệu: "chọn nhiều nhất các khoảng không giao nhau" -> sort theo giờ kết thúc

import java.util.Arrays;

public class ActivitySelection {
    // a[i] = {start, end}
    static int maxActivities(int[][] a) {
        // Sắp xếp theo giờ KẾT THÚC tăng dần (mấu chốt của tham lam)
        Arrays.sort(a, (x, y) -> x[1] - y[1]);
        int cnt = 0, lastEnd = Integer.MIN_VALUE;
        for (int[] act : a)
            if (act[0] >= lastEnd) {  // không trùng với hoạt động đã chọn trước
                cnt++;
                lastEnd = act[1];     // cập nhật mốc kết thúc
            }
        return cnt;
    }

    public static void main(String[] args) {
        // {1,4} {3,5} {0,6} {5,7} {8,9} -> chọn được {1,4} {5,7} {8,9}
        assert maxActivities(new int[][]{{1,4},{3,5},{0,6},{5,7},{8,9}}) == 3;
        assert maxActivities(new int[][]{}) == 0;
        System.out.println("OK"); // chạy: java -ea ActivitySelection
    }
}
