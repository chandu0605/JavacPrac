import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args){

        ArrayList<String> arr = new ArrayList<>();

        System.out.println("Intial Size of an Array: "+arr.size());

        //Adding elements into an array

        arr.add("B");
        arr.add("X");
        arr.add(1,"C");
        arr.addFirst("A");
        arr.add("D");
        arr.add("Y");
        arr.add("Z");

        System.out.println("After adding elements into an array: "+arr.size());

        arr.remove("X");
        arr.remove(3);
        arr.removeLast();

        System.out.println("Size of an Array after Deletions: "+arr.size());
        System.out.println("Reverse order of an Array: "+arr.reversed());


    }
}
