
class ListNode {
    int key, val;
    ListNode next, prev;

    public ListNode(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class LRUCache {
    int max;
    ListNode head, tail;
    HashMap<Integer, ListNode> map;

    public LRUCache(int capacity) {
        max = capacity;
        map = new HashMap<>();
    }

    void remove(ListNode node) {
        if(node == head) head = node.next;
        if(node == tail) tail = node.prev;

        if(node.prev != null) node.prev.next = node.next;
        if(node.next != null) node.next.prev = node.prev;

        node.next = null;
        node.prev = null;
    }

    void insert(ListNode node) {
        node.next = head;
        node.prev = null;

        if(head != null) head.prev = node;
        head = node;

        if(tail == null) tail = node;
    }

    public int get(int key) {
        if(!map.containsKey(key)) return -1;

        ListNode node = map.get(key);

        remove(node);
        insert(node);

        return node.val;
    }

    public void put(int key, int value) {
        if(map.containsKey(key)) {
            ListNode node = map.get(key);
            node.val = value;

            remove(node);
            insert(node);
            return;
        }

        if(map.size() == max) {
            map.remove(tail.key);
            remove(tail);
        }

        ListNode node = new ListNode(key, value);
        insert(node);
        map.put(key, node);
    }
}
