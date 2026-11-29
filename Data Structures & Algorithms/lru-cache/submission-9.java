class LRUCache {

    private int capacity;
    private List<int[]> lru = new ArrayList<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        lru = new ArrayList<>();    
    }
            
    public int get(int key) {
        for(int i = 0; i < lru.size(); i++) {
            if(lru.get(i)[0] == key) {

                int[] temp = lru.remove(i);
                lru.add(temp);
                return temp[1];
            }
        }
        return -1;
    }
    
    public void put(int key, int value) {

        for(int i = 0; i < lru.size(); i++) {
            if(lru.get(i)[0] == key) {

                int[] temp = lru.remove(i);
                temp[1] = value;
                lru.add(temp);
                return;
            }
        }

        if(this.capacity == lru.size()) {
            lru.remove(0);
        }

        lru.add(new int[]{key, value});

    }

}

