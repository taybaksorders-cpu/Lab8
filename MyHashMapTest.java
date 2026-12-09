import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MyHashMapTest {
    @Test
    public void putReturnsPreviousValueWhenUpdatingKey() {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        assertEquals(null, map.put("key", 1));
        assertEquals(Integer.valueOf(1), map.put("key", 2));
    }
}
