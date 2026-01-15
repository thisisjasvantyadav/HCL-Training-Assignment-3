package Assignment3.Question1;
import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {

        // Constructors
        ArrayList<String> list1 = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>(10);
        ArrayList<String> list3 = new ArrayList<>(list1);

        // add()
        list1.add("Java");
        list1.add("Python");
        list1.add("C++");

        // add(index, element)
        list1.add(1, "C");

        // size()
        System.out.println("Size: " + list1.size());

        // get()
        System.out.println("Element at index 2: " + list1.get(2));

        // set()
        list1.set(2, "JavaScript");

        // contains()
        System.out.println("Contains Java: " + list1.contains("Java"));

        // indexOf()
        System.out.println("Index of Java: " + list1.indexOf("Java"));

        // isEmpty()
        System.out.println("Is Empty: " + list1.isEmpty());

        // remove(index)
        list1.remove(1);

        // remove(object)
        list1.remove("C++");

        // iterator()
        Iterator<String> it = list1.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // toArray()
        Object[] arr = list1.toArray();

        // addAll()
        list2.addAll(list1);

        // clear()
        list3.clear();

        // ensureCapacity()
        list1.ensureCapacity(20);

        // trimToSize()
        list1.trimToSize();

        System.out.println("Final List: " + list1);
    }
}
