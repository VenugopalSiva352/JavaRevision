package org.learning.collections.List;
import java.util.*;
/*
Ideal for storing and accessing large data in a resizable array when random access via index is frequent,
and insertion or deletion usually occurs at the end.
•Used in applications such as caching data loaded from a database, maintaining ordered lists for UI, and batch-processing elements
*/
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> list = getStrings();

        System.out.println("Is empty? " + list.isEmpty());
        System.out.println(list.set(2,"Gopal"));//returns the old element(replaced)
        System.out.println("Contains Gopal? " + list.contains("Gopal"));
        System.out.println(list.get(3));
        System.out.println("index of Charlie :"+list.indexOf("Charlie"));//lastIndexOf
        System.out.println(list);
        //list.replaceAll((string)->  "Gopi");
        //System.out.println("Remove if name is Syam :"+list.removeIf(str->str.equals("Syam")));

        //System.out.println(list.retainAll(List.of("Bravo","Charlie")));//only keeps all the occurences of given elements - boolean
        System.out.println("Size of list :"+list.size());
       // System.out.println(list.remove("Alpha"));
        String[] strArr=new String[20];
        System.out.println("Converted list to Array :"+Arrays.toString(list.toArray(strArr)));

        //Iterate(list);//only for forward traversal - not used for modification
        listIterator(list);//used for both traversl and modifcation
        list.clear();//makes the list empty
        System.out.println("Printing list at the end :"+list);

    }

    private static void listIterator(ArrayList<String> list) {
        ListIterator listIterator= list.listIterator();

            while(listIterator.hasNext()) {
                System.out.println(listIterator.next());
                listIterator.add("jbcbu");
            }
    }

    private static void Iterate(ArrayList<String> list) {
        Iterator<String> iterator = list.iterator();
       while(iterator.hasNext()){
                System.out.println("Str at "+ list.indexOf(iterator.next())+" :"+iterator.next());

        }
    }

    private static ArrayList<String> getStrings() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Alpha");
        list.add("Bravo");
        list.add("Charlie");
        list.add("Bran");
        list.addAll(List.of("Raju","Syam","Sundar","Siva"));
        return list;
    }

}

