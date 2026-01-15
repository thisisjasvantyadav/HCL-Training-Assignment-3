package Assignment3.Question4;

import java.util.*;

public class HashTableDemo {
    public static void main(String[] args) {

        // Constructors
        Hashtable<Integer, String> ht1 = new Hashtable<>();
        Hashtable<Integer, String> ht2 = new Hashtable<>(10);
        Hashtable<Integer, String> ht3 = new Hashtable<>(10, 0.75f);
        Hashtable<Integer, String> ht4 = new Hashtable<>(ht1);

        // put()
        ht1.put(1, "Apple");
        ht1.put(2, "Banana");
        ht1.put(3, "Mango");

        // get()
        System.out.println(ht1.get(1));

        // containsKey()
        System.out.println(ht1.containsKey(2));

        // containsValue()
        System.out.println(ht1.containsValue("Mango"));

        // size()
        System.out.println("Size: " + ht1.size());

        // isEmpty()
        System.out.println("Is Empty: " + ht1.isEmpty());

        // remove()
        ht1.remove(2);

        // replace()
        ht1.replace(3, "Orange");

        // keySet()
        System.out.println("Keys: " + ht1.keySet());

        // values()
        System.out.println("Values: " + ht1.values());

        // entrySet()
        System.out.println("Entries: " + ht1.entrySet());

        // putIfAbsent()
        ht1.putIfAbsent(4, "Grapes");

        // Enumeration
        Enumeration<String> e = ht1.elements();
        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }

        // forEach()
        ht1.forEach((k, v) -> System.out.println(k + ":" + v));

        // clear()
        ht4.clear();
    }
}

