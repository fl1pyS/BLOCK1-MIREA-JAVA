package BLOCK6.lab27_3_mirea;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class hashtab {
    private static final int CAPACITY = 16;
    private final List<List<Entry>> table = new ArrayList<>();
    private static class Entry {
        private final String key;
        private String value;

        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }



    public hashtab() {
        hashtabInit();
    }
    public void hashtabInit() {
        table.clear();
        for (int i = 0; i < CAPACITY; i++) {
            table.add(new LinkedList<>());
        }
    }
    public int hashtabHash(String key) {
        return Math.floorMod(key.hashCode(), CAPACITY);
    }
    public void hashtabAdd(String key, String value) {
        List<Entry> bucket = table.get(hashtabHash(key));
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        bucket.add(new Entry(key, value));
    }
    public String hashtabLookup(String key) {
        for (Entry entry : table.get(hashtabHash(key))) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }
    public boolean hashtabDelete(String key) {
        return table.get(hashtabHash(key))
                .removeIf(entry -> entry.key.equals(key));
    }
}
