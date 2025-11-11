package avl;
public class Entry<K extends Comparable<K>, V> implements Comparable<Entry<K, V>> {
    private K key;
    private V value;

    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
    }
    public K getKey() { return key; }
    public V getValue() { return value; }
    public void setKey(K newKey) { key = newKey; }
    public void setValue(V newValue) { value = newValue; }

    @Override
    public int compareTo(Entry<K, V> otra) {
        return key.compareTo(otra.key);
    }
    @Override
    public String toString() {
        return "<" + key + ", " + value + ">";
    }
}