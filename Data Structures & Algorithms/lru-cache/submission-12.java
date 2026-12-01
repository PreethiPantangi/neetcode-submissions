class LRUCache {

    class Node {

        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.prev = null;
            this.next = null;
        }
    }

    private final Map<Integer, Node> map;
    private final Node head;
    private final Node tail;
    private final int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);

        this.head.next = this.tail;
        this.tail.prev = this.head;

        map = new HashMap<>();
    }
            
    public int get(int key) {

        if(map.containsKey(key)) {

            Node node = map.get(key);
            removeNode(node);
            insertAtHead(node);
            return node.value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {

            Node node = map.get(key);
            removeNode(node);
            node.value = value;
            insertAtHead(node);
            return;
        }

        if(this.capacity == this.map.size()) {
            removeNodeAtTail();
        }

        Node newNode = new Node(key, value);
        insertAtHead(newNode);
        map.put(key, newNode);
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAtHead(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;

    }

    private void removeNodeAtTail() {

        Node node = tail.prev;
        removeNode(node);
        map.remove(node.key);

    }

}

