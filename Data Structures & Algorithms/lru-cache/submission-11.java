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
    
    private int capacity;
    private Map<Integer, Node> cache;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);

        this.head.next = this.tail;
        this.tail.prev = this.head;
    }
            
    public int get(int key) {
        if(cache.containsKey(key))  {

            Node node = cache.get(key);
            removeNode(node);
            insertAtHead(node);
            return node.value;
        }
        return -1;
    }
    
    public void put(int key, int value) {

        if(cache.containsKey(key))  {

            Node node = cache.get(key);
            removeNode(node);
            node.value = value;
            insertAtHead(node);
            return;
        }

        if(this.capacity == this.cache.size()) {
            removeNodeAtTail();
        }

        Node newNode = new Node(key, value);
        insertAtHead(newNode);
        cache.put(key, newNode);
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
        Node node = this.tail.prev;
        removeNode(node);
        cache.remove(node.key);
    }
}

