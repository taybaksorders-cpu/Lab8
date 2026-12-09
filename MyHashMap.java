import java.util.AbstractMap.SimpleEntry;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/**
 * The MyHashMap class implements the Map ADT using a hashtable.
 * 
 * @author Your Name Here!
 */
public class MyHashMap<K, V> {
    public LinkedList<SimpleEntry<K, V>>[] hashtable;
    public int size;

    /** The initial length to use for the hashtable. */
    private static final int INITIAL_LENGTH = 11;

    /** The load factor to use for deciding when to resize our hashtable. */
    private static final float LOAD_FACTOR = 0.75f;

    /** An array of possible table sizes. */
    private static final int TABLE_SIZE[] = { 5, 11, 23, 47, 97, 197, 397, 797, 1597, 3203, 6421, 12853, 25717, 51437,
            102877, 205759, 411527, 823117, 1646237, 3292489, 6584983, 13169977, 26339969, 52679969, 105359939,
            210719881, 421439783, 842879579, 1685759167 };

    /**
     * Creates a new MyHashMap.
     */
    public MyHashMap() {
        this.size = 0;
        this.hashtable = createTable(INITIAL_LENGTH);
    }

    private SimpleEntry<K, V> find(K key){
        int hash = key.hashCode() & Integer.MAX_VALUE;
        int index = hash %  hashtable.length;
        LinkedList<SimpleEntry<K,V>> thisList = hashtable[index];
        for(SimpleEntry<K,V> entry : thisList){
            if(entry.getKey().equals(key) == true){
                return entry;
            }
        }
        return null;
    }

    public V get(K key){
        SimpleEntry<K, V> found = find(key);
        if (found != null){
            return found.getValue();
        }
        return null;
    }

    private void insert(SimpleEntry<K, V> entry){
        K key = entry.getKey();
        int hash = key.hashCode() & Integer.MAX_VALUE;
        int index = hash %  hashtable.length; 
        LinkedList<SimpleEntry<K,V>> thisList = hashtable[index];
        thisList.add(entry);
    }

    public V put(K key, V value){
        if (find(key) != null){
            SimpleEntry<K,V> found = find(key);
            V oldVal = found.getValue();
            found.setValue(value);
            return oldVal;
        }
        else{
            SimpleEntry<K, V> entry = new SimpleEntry<K, V>(key, value);
            insert(entry);
            this.size += 1;
        }
        if (this.size > LOAD_FACTOR*hashtable.length){
            resize();
        }
        return null;
    }

    private void resize(){
        LinkedList<SimpleEntry<K,V>>[] savedTable = hashtable;
        hashtable = createTable(hashtable.length * 2);
        for(int i = 0; i < savedTable.length; i++){
            for(SimpleEntry<K,V> entry : savedTable[i]){
                put(entry.getKey(), entry.getValue());
                
            }
        }
    }

    private void removeEntry(SimpleEntry<K, V> entry){
        K key = entry.getKey();
        int hash = key.hashCode() & Integer.MAX_VALUE;
        int index = hash %  hashtable.length; 
        LinkedList<SimpleEntry<K,V>> thisList = hashtable[index];
        thisList.remove(entry);
    }

    public V remove(K key){
        if (find(key) != null){
            SimpleEntry<K,V> saved = find(key);
            removeEntry(saved);
            this.size--;
            return saved.getValue();
        }
        return null;
    }
    public Set<SimpleEntry<K, V>> entrySet(){
        HashSet<SimpleEntry<K, V>> hashSet = new HashSet<SimpleEntry<K, V>>();
        for(LinkedList<SimpleEntry<K,V>> list: hashtable){
            hashSet.addAll(list);
        }
        return hashSet;
    }
    public boolean containsKey(K key){
        if(find(key) != null){
            return true;
        }
        return false;
    }

    public boolean containsValue(V value){
        for(LinkedList<SimpleEntry<K,V>> list: hashtable){
            for(SimpleEntry<K,V> entry : list){
                if(entry.getValue().equals(value)){
                    return true;
                }
            }
        }
        return false;
    }

    
    /**
     * Create a new array of {@link LinkedList}s with a prime length.
     * 
     * @param length The minimum length of the array
     * 
     * @return The new array with empty {@link LinkedList}s
     */
    @SuppressWarnings("unchecked")
    private LinkedList<SimpleEntry<K, V>>[] createTable(int length) {
        // get the closest prime length
        for (int primeCapacity : TABLE_SIZE) {
            if (primeCapacity >= length) {
                length = primeCapacity;
                break;
            }
        }

        // create the array of empty lists
        LinkedList<SimpleEntry<K, V>>[] list = (LinkedList<SimpleEntry<K, V>>[]) new LinkedList[length];
        for (int i = 0; i < list.length; i++) {
            list[i] = new LinkedList<SimpleEntry<K, V>>();
        }

        return list;
    }

    public int size(){
        int num = 0;
        for(LinkedList<SimpleEntry<K, V>> list : hashtable){
            if (list != null){
                num += 1;
            } 
        }
        return num;
    }

    public boolean isEmpty(){
        if(this.size == 0){
            return true;
        }
        return false;
    }

    public void clear(){
        for(LinkedList<SimpleEntry<K, V>> list : hashtable){
            list.clear();
        }
    }
}
