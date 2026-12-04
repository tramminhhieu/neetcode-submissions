class TimeMap {

    // Mỗi phiên bản gồm (timestamp, value)
    private static class Entry {
        final int timestamp;
        final String value;

        Entry(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    private final Map<String, List<Entry>> store;

    public TimeMap() {
        store = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        // computeIfAbsent: nếu key chưa có thì tạo list mới, rồi add vào cuối
        // Timestamp tăng dần → add cuối vẫn giữ list sorted
        store.computeIfAbsent(key, k -> new ArrayList<>())
             .add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Entry> entries = store.get(key);
        if (entries == null) {
            return "";   // key chưa từng được set
        }

        // Binary search: tìm Entry có timestamp LỚN NHẤT mà <= timestamp
        String result = "";
        int left = 0;
        int right = entries.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Entry entry = entries.get(mid);

            if (entry.timestamp <= timestamp) {
                result = entry.value;  // ứng viên hợp lệ → ghi nhận
                left = mid + 1;        // thử tìm phiên bản mới hơn bên phải
            } else {
                right = mid - 1;       // phiên bản này "ở tương lai" → bỏ
            }
        }
        return result;
    }
}