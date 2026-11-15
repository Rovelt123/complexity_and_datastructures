package app;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayVSLinked {
    private static final int repetitions = 10000;
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();


        for (int i = 1; i <= 500000; i++) {
            list.add(i);
            linkedList.add(i);
        }

        //compareGet(list, linkedList);
        //compareAdd(list, linkedList);
        //compareRemove(list, linkedList);
        compareAddInFront(list, linkedList);
    }


    public static void compareGet(ArrayList<Integer> list, LinkedList<Integer> linkedList) {

        long listStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            list.get(250000);
        }
        long listEndTime = System.nanoTime();
        long linkedStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            linkedList.get(250000);
        }
        long linkedEndTime = System.nanoTime();

        System.out.println("List time:");
        System.out.println(listEndTime - listStartTime);
        System.out.println("Linked list time:");
        System.out.println(linkedEndTime - linkedStartTime);
    }

    public static void compareAdd(ArrayList<Integer> list, LinkedList<Integer> linkedList) {
        long listStartTime = System.nanoTime();
        list.add(250000, 99);
        long listEndTime = System.nanoTime();
        long linkedStartTime = System.nanoTime();
        linkedList.add(250000, 99);
        long linkedEndTime = System.nanoTime();


        System.out.println("List time:");
        System.out.println(listEndTime - listStartTime);
        System.out.println("Linked list time:");
        System.out.println(linkedEndTime - linkedStartTime);
    }

    public static void compareRemove(ArrayList<Integer> list, LinkedList<Integer> linkedList) {
        long listStartTime = System.nanoTime();
        list.remove(250000);
        long listEndTime = System.nanoTime();
        long linkedStartTime = System.nanoTime();
        linkedList.remove(250000);
        long linkedEndTime = System.nanoTime();


        System.out.println("List time:");
        System.out.println(listEndTime - listStartTime);
        System.out.println("Linked list time:");
        System.out.println(linkedEndTime - linkedStartTime);
    }

    public static void compareAddInFront(ArrayList<Integer> list, LinkedList<Integer> linkedList) {
        long listStartTime = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            list.add(0, i);
        }
        long listEndTime = System.nanoTime();
        long linkedStartTime = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            linkedList.add(0, i);
        }
        long linkedEndTime = System.nanoTime();

        System.out.println("List time:");
        System.out.println(listEndTime - listStartTime);
        System.out.println("Linked list time:");
        System.out.println(linkedEndTime - linkedStartTime);

    }
}


