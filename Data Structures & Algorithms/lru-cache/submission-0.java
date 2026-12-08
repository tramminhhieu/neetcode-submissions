class LRUCache {

    private static class Node {
        int key, val;
        Node prev, next;
        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0); // dummy: phía cũ nhất
    private final Node tail = new Node(0, 0); // dummy: phía mới nhất

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        remove(node);        // gỡ khỏi vị trí cũ
        insertAtEnd(node);   // đưa lên "mới dùng nhất"
        return node.val;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.val = value;    // key đã có: chỉ cập nhật value
            remove(node);
            insertAtEnd(node);
        } else {
            if (map.size() == capacity) {
                Node lru = head.next;   // node cũ nhất
                remove(lru);
                map.remove(lru.key);    // phải xóa cả trong map (cần lưu key trong node)
            }
            Node newNode = new Node(key, value);
            map.put(key, newNode);
            insertAtEnd(newNode);
        }
    }

    // gỡ node khỏi list (không đụng tới map)
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // chèn node ngay trước tail (vị trí mới dùng nhất)
    private void insertAtEnd(Node node) {
        node.prev = tail.prev;
        node.next = tail;
        tail.prev.next = node;
        tail.prev = node;
    }
}