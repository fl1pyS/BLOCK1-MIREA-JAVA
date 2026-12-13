package BLOCK6.lab28_3_mirea;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class DoubleHashTable {
    private static final int CAPACITY = 16;
    private final List<List<Entry>> table = new ArrayList<>();

    private static class Entry {
        private final double key;
        private String value;

        Entry(double key, String value) {
            this.key = key;
            this.value = value;
        }
    }
    public DoubleHashTable() {
        init();
    }



    private void init() {
        table.clear();
        for (int i = 0; i < CAPACITY; i++) {
            table.add(new LinkedList<>());
        }
    }
    private int hash(double key) {
        return Math.floorMod(Double.hashCode(key), CAPACITY);
    }
    public void put(double key, String value) {
        List<Entry> bucket = table.get(hash(key));

        for (Entry entry : bucket) {
            if (Double.compare(entry.key, key) == 0) {
                entry.value = value;
                return;
            }
        }

        bucket.add(new Entry(key, value));
    }
    public String get(double key) {
        for (Entry entry : table.get(hash(key))) {
            if (Double.compare(entry.key, key) == 0) {
                return entry.value;
            }
        }

        return null;
    }


    public boolean remove(double key) {
        return table.get(hash(key))
                .removeIf(entry -> Double.compare(entry.key, key) == 0);
    }
}