class LRUCache {
    private static class Node {
        final int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final HashMap<Integer, Node> map = new HashMap<>();
    private Node head; // Least recently used
    private Node tail; // Most recently used

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }

        moveToTail(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            moveToTail(node);
            return;
        }

        Node newNode = new Node(key, value);
        map.put(key, newNode);
        appendToTail(newNode);

        if (map.size() > capacity) {
            Node oldest = head;
            unlink(oldest);
            map.remove(oldest.key);
        }
    }

    private void moveToTail(Node node) {
        if (node == tail) {
            return;
        }

        unlink(node);
        appendToTail(node);
    }

    private void unlink(Node node) {
        if (node.prev == null) {
            head = node.next;
        } else {
            node.prev.next = node.next;
        }

        if (node.next == null) {
            tail = node.prev;
        } else {
            node.next.prev = node.prev;
        }
    }

    private void appendToTail(Node node) {
        node.prev = tail;
        node.next = null;

        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }

        tail = node;
    }
}