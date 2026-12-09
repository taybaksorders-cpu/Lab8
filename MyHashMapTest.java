import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleEntry;
import java.util.Set;
import org.junit.Test;

public class MyHashMapTest {
    @Test
    public void putReturnsPreviousValueWhenUpdatingKey() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        assertEquals(null, map.put("key", 1));
        assertEquals(Integer.valueOf(1), map.put("key", 2));
    }

    @Test
    public void removeEntryRemovesTheKeyValuePair() throws Exception {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("key", 1);
        map.put("other", 2);

        Method removeEntry = MyHashMap.class.getDeclaredMethod("removeEntry", SimpleEntry.class);
        removeEntry.setAccessible(true);
        removeEntry.invoke(map, new SimpleEntry<>("key", 1));

        assertNull(map.get("key"));
        assertEquals(Integer.valueOf(2), map.get("other"));
        assertEquals(2, map.size);
    }

    @Test
    public void removeReturnsValueRemovesPairAndUpdatesSize() {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("key", 1);
        map.put("other", 2);

        assertEquals(Integer.valueOf(1), map.remove("key"));
        assertNull(map.get("key"));
        assertEquals(Integer.valueOf(2), map.get("other"));
        assertEquals(1, map.size);

        assertNull(map.remove("missing"));
        assertEquals(1, map.size);
    }

    @Test
    public void entrySetContainsAllEntriesAndHasCorrectSize() {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("first", 1);
        map.put("second", 2);
        map.put("third", 2);

        Set<SimpleEntry<String, Integer>> entries = map.entrySet();

        assertEquals(3, entries.size());
        assertTrue(entries.contains(new SimpleEntry<>("first", 1)));
        assertTrue(entries.contains(new SimpleEntry<>("second", 2)));
        assertTrue(entries.contains(new SimpleEntry<>("third", 2)));
        assertFalse(entries.contains(new SimpleEntry<>("missing", 3)));
    }

    @Test
    public void containsKeyFindsPresentKeysOnly() {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("key", 1);

        assertTrue(map.containsKey("key"));
        assertFalse(map.containsKey("missing"));
    }

    @Test
    public void containsValueFindsPresentValuesOnly() {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("first", 1);
        map.put("second", 2);

        assertTrue(map.containsValue(1));
        assertTrue(map.containsValue(2));
        assertFalse(map.containsValue(3));
    }
}
