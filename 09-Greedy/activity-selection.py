# CODE4LIFE - Series Lập Trình | Ngôn ngữ: Python
# Activity Selection - Chọn nhiều hoạt động nhất không trùng giờ (tham lam)
# Time: O(n log n) do sắp xếp | Space: O(1)
# Tham lam: LUÔN chọn hoạt động KẾT THÚC SỚM NHẤT -> chừa nhiều thời gian nhất
# Dấu hiệu: "chọn nhiều nhất các khoảng không giao nhau" -> sort theo giờ kết thúc

def max_activities(activities):
    """activities = danh sách (start, end)."""
    # Sắp xếp theo giờ KẾT THÚC tăng dần (mấu chốt của tham lam)
    activities = sorted(activities, key=lambda x: x[1])
    cnt, last_end = 0, float("-inf")
    for s, e in activities:
        if s >= last_end:     # không trùng với hoạt động đã chọn trước
            cnt += 1
            last_end = e      # cập nhật mốc kết thúc
    return cnt


if __name__ == "__main__":
    # (1,4) (3,5) (0,6) (5,7) (8,9) -> chọn được (1,4) (5,7) (8,9)
    assert max_activities([(1,4),(3,5),(0,6),(5,7),(8,9)]) == 3
    assert max_activities([]) == 0
    print("OK")
