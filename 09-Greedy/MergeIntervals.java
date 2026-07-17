// CODE4LIFE - Series Lập Trình | Ngôn ngữ: Java
// Merge Intervals - Gộp các khoảng giao nhau
// Time: O(n log n) do sắp xếp | Space: O(n)
// Ý tưởng: sort theo điểm BẮT ĐẦU; khoảng sau giao khoảng trước -> nới rộng đuôi
// Dấu hiệu: "gộp / đếm khoảng thời gian chồng lấn" -> sort + quét 1 lượt

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    static int[][] mergeIntervals(int[][] a) {
        if (a.length == 0) return new int[0][];
        Arrays.sort(a, (x, y) -> x[0] - y[0]);    // sort theo điểm bắt đầu
        List<int[]> res = new ArrayList<>();
        res.add(a[0]);
        for (int i = 1; i < a.length; i++) {
            int[] last = res.get(res.size() - 1);
            if (a[i][0] <= last[1])               // giao với khoảng cuối -> gộp
                last[1] = Math.max(last[1], a[i][1]);
            else
                res.add(a[i]);                    // rời nhau -> mở khoảng mới
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] r = mergeIntervals(new int[][]{{1,3},{2,6},{8,10},{15,18}});
        assert Arrays.deepEquals(r, new int[][]{{1,6},{8,10},{15,18}});
        int[][] r2 = mergeIntervals(new int[][]{{1,4},{4,5}}); // chạm nhau cũng gộp
        assert Arrays.deepEquals(r2, new int[][]{{1,5}});
        System.out.println("OK"); // chạy: java -ea MergeIntervals
    }
}
