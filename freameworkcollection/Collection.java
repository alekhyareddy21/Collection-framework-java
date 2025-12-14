// Collection framework  is a set of classes and interfaces used to store and manipulate group of objects
// Arraylist example

package freameworkcollection;

import java.util.ArrayList;
public class Collection {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(10);

        System.out.println(list);
    }
}
