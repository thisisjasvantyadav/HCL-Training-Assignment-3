package Assignment3.Question3;

import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {

        // Constructors
        HashMap<Integer, String> map1 = new HashMap<>();
        HashMap<Integer, String> map2 = new HashMap<>(16);
        HashMap<Integer, String> map3 = new HashMap<>(16, 0.75f);
        HashMap<Integer, String> map4 = new HashMap<>(map1);

        // put()
        map1.put(1, "Java");
        map1.put(2, "Python");
        map1.put(3, "C++");

        // get()
        System.out.println(map1.get(2));

        // containsKey()
        System.out.println(map1.containsKey(1));

        // containsValue()
        System.out.println(map1.containsValue("Java"));

        // size()
        System.out.println("Size: " + map1.size());

        // isEmpty()
        System.out.println("Is Empty: " + map1.isEmpty());

        // remove()
        map1.remove(3);

        // replace()
        map1.replace(2, "JavaScript");

        // keySet()
        System.out.println("Keys: " + map1.keySet());

        // values()
        System.out.println("Values: " + map1.values());

        // entrySet()
        System.out.println("Entries: " + map1.entrySet());

        // putIfAbsent()
        map1.putIfAbsent(4, "C");

        // getOrDefault()
        System.out.println(map1.getOrDefault(5, "Not Found"));

        // forEach()
        map1.forEach((k, v) -> System.out.println(k + " " + v));

        // clear()
        map4.clear();
    }
}

