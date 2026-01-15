package Assignment3.Question5;

import java.util.*;

public class TreeMapDemo {
    public static void main(String[] args) {

        // Constructors
        TreeMap<Integer, String> tm1 = new TreeMap<>();
        TreeMap<Integer, String> tm2 = new TreeMap<>(Collections.reverseOrder());
        TreeMap<Integer, String> tm3 = new TreeMap<>(tm1);

        // put()
        tm1.put(1, "Red");
        tm1.put(2, "Green");
        tm1.put(3, "Blue");

        // get()
        System.out.println(tm1.get(2));

        // firstKey()
        System.out.println("First Key: " + tm1.firstKey());

        // lastKey()
        System.out.println("Last Key: " + tm1.lastKey());

        // higherKey()
        System.out.println("Higher than 1: " + tm1.higherKey(1));

        // lowerKey()
        System.out.println("Lower than 3: " + tm1.lowerKey(3));

        // containsKey()
        System.out.println(tm1.containsKey(2));

        // containsValue()
        System.out.println(tm1.containsValue("Red"));

        // size()
        System.out.println("Size: " + tm1.size());

        // isEmpty()
        System.out.println("Is Empty: " + tm1.isEmpty());

        // keySet()
        System.out.println("Keys: " + tm1.keySet());

        // values()
        System.out.println("Values: " + tm1.values());

        // entrySet()
        System.out.println("Entries: " + tm1.entrySet());

        // remove()
        tm1.remove(2);

        // forEach()
        tm1.forEach((k, v) -> System.out.println(k + " -> " + v));

        // clear()
        tm3.clear();
    }
}

