class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;

        Map<Node, Node> map = new HashMap<>(); // key: node gốc, value: node copy

        // Lượt 1: tạo node copy cho mọi node gốc (chưa nối gì)
        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        // Lượt 2: nối next và random cho node copy thông qua map
        curr = head;
        while (curr != null) {
            Node copy = map.get(curr);
            copy.next = map.get(curr.next);       // curr.next == null -> get(null) trả về null
            copy.random = map.get(curr.random);   // random == null -> null
            curr = curr.next;
        }

        return map.get(head);
    }
}