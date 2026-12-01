package Lab_13;

import java.util.ArrayList;
import java.util.List;

class Dictionary<K, V> {
    private List<K> keyList = new ArrayList<K>();
    private List<V> valueList = new ArrayList<V>();

    void put(K key, V value) {
        for (int i = 0; i < keyList.size(); i++) {
            if (keyList.get(i).equals(key)) {
                valueList.set(i, value);
                return;
            }
        }
        keyList.add(key);
        valueList.add(value);
    }

    V get(K key) {
        for (int i = 0; i < keyList.size(); i++) {
            if (keyList.get(i).equals(key)) {
                return valueList.get(i);
            }
        }
        return null;
    }

    boolean isEmpty() {
        return keyList.isEmpty();
    }

    List<K> keys() {
        return keyList;
    }

    List<V> values() {
        return valueList;
    }
}

public class Lab5 {
    public static void main(String[] args) {
        Dictionary<String, Integer> ages = new Dictionary<String, Integer>();
        ages.put("Ivan", 20);
        ages.put("Petr", 35);
        ages.put("Ivan", 21);
        System.out.println(ages.get("Ivan"));
        System.out.println(ages.get("Anna"));
        System.out.println(ages.isEmpty());
        System.out.println(ages.keys());
        System.out.println(ages.values());
    }
}