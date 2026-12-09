import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleEntry;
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
}
