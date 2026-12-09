import java.util.*;
public final class LRUCache {
    private final int capacity;
    private final LinkedHashMap<Integer,Integer> entries=new LinkedHashMap<>(16,.75f,true);
    public LRUCache(int capacity) { if(capacity<0)throw new IllegalArgumentException();this.capacity=capacity; }
    public int get(int key) { return entries.getOrDefault(key,-1); }
    public void put(int key,int value) {
        entries.put(key,value);
        if(entries.size()>capacity){var oldest=entries.keySet().iterator();oldest.next();oldest.remove();}
    }
}
