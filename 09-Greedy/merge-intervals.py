# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Merge Intervals - Gộp các khoảng giao nhau
# Time: O(n log n) do sắp xếp | Space: O(n)
# Ý tưởng: sort theo điểm BẮT ĐẦU; khoảng sau giao khoảng trước -> nới rộng đuôi
# Dấu hiệu: "gộp / đếm khoảng thời gian chồng lấn" -> sort + quét 1 lượt

def merge_intervals(a):
    if not a:
        return []
    a = sorted(a)                        # sort theo điểm bắt đầu
    res = [list(a[0])]
    for s, e in a[1:]:
        if s <= res[-1][1]:              # giao với khoảng cuối -> gộp
            res[-1][1] = max(res[-1][1], e)
        else:
            res.append([s, e])           # rời nhau -> mở khoảng mới
    return [tuple(x) for x in res]


if __name__ == "__main__":
    assert merge_intervals([(1,3),(2,6),(8,10),(15,18)]) == [(1,6),(8,10),(15,18)]
    assert merge_intervals([(1,4),(4,5)]) == [(1,5)]   # chạm nhau cũng gộp
    assert merge_intervals([]) == []
    print("OK")
