package Assignment3.Question2;

import java.util.*;

public class VectorDemo {
    public static void main(String[] args) {

        // Constructors
        Vector<Integer> v1 = new Vector<>();
        Vector<Integer> v2 = new Vector<>(5);
        Vector<Integer> v3 = new Vector<>(5, 2);
        Vector<Integer> v4 = new Vector<>(v1);

        // add()
        v1.add(10);
        v1.add(20);
        v1.add(30);

        // addElement()
        v1.addElement(40);

        // size()
        System.out.println("Size: " + v1.size());

        // capacity()
        System.out.println("Capacity: " + v1.capacity());

        // get()
        System.out.println("Element at index 1: " + v1.get(1));

        // elementAt()
        System.out.println("Element at index 2: " + v1.elementAt(2));

        // set()
        v1.set(1, 25);

        // contains()
        System.out.println("Contains 30: " + v1.contains(30));

        // firstElement()
        System.out.println("First: " + v1.firstElement());

        // lastElement()
        System.out.println("Last: " + v1.lastElement());

        // remove()
        v1.remove(0);

        // removeElement()
        v1.removeElement(30);

        // isEmpty()
        System.out.println("Is Empty: " + v1.isEmpty());

        // Enumeration
        Enumeration<Integer> e = v1.elements();
        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }

        // clear()
        v4.clear();
    }
}

