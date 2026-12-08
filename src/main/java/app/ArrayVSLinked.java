package app;

import app.TimeTest.TimeTest;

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
        new TimeTest() {
            protected void operation(int i) {
                list.get(250000);
            }
        }.run("List time:", repetitions);

        new TimeTest() {
            protected void operation(int i) {
                linkedList.get(250000);
            }
        }.run("Linked list time:", repetitions);
    }

    public static void compareAdd(ArrayList<Integer> list, LinkedList<Integer> linkedList) {
        new TimeTest() {
            protected void operation(int i) {
                list.add(250000, 99);
            }
        }.run("List time:", 1);

        new TimeTest() {
            protected void operation(int i) {
                linkedList.add(250000, 99);
            }
        }.run("Linked list time:", 1);
    }

    public static void compareRemove(ArrayList<Integer> list, LinkedList<Integer> linkedList) {
        new TimeTest() {
            protected void operation(int i) {
                list.remove(250000);
            }
        }.run("List time:", 1);

        new TimeTest() {
            protected void operation(int i) {
                linkedList.remove(250000);
            }
        }.run("Linked list time:", 1);
    }

    public static void compareAddInFront(ArrayList<Integer> list, LinkedList<Integer> linkedList) {
        new TimeTest() {
            protected void operation(int i) {
                list.add(0, i);
            }
        }.run("List time:", repetitions);

        new TimeTest() {
            protected void operation(int i) {
                linkedList.add(0, i);
            }
        }.run("Linked list time:", repetitions);
    }
}
