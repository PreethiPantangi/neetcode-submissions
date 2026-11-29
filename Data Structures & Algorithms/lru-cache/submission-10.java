class LRUCache {

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
            this.prev = null;
        }
    }

    private int capacity;
    Map<Integer, Node> map;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }
            
    public int get(int key) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            removeNode(node);
            addNodeAtHead(node);

            return node.value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            removeNode(node);
            node.value = value;
            addNodeAtHead(node);

            return;
        }

        if(map.size() == this.capacity) {
            removeNodeAtTail();
        }

        Node newNode = new Node(key, value);
        addNodeAtHead(newNode);
        map.put(key, newNode);
    }

    private void removeNode(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;

    }

    private void addNodeAtHead(Node node) {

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

