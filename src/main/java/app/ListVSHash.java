package app;

import app.TimeTest.TimeTest;

import java.util.ArrayList;
import java.util.HashSet;

public class ListVSHash {

    private static final int repetitions = 10000;

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> hashSet = new HashSet<>();


        for (int i = 1; i <= 500000; i++) {
            list.add(i);
            hashSet.add(i);
        }
        //compare(list, hashSet, 1);      // første værdi
        //compare(list, hashSet, 500000); // sidste værdi
        compare(list, hashSet, 999999);   // findes ikke
    }

    public static void compare(ArrayList<Integer> list, HashSet<Integer> hashSet, int value) {
        new TimeTest() {
            protected void operation(int i) {
                list.contains(value);
            }
        }.run("List time:", repetitions);

        new TimeTest() {
            protected void operation(int i) {
                hashSet.contains(value);
            }
        }.run("Hashed list time:", repetitions);
    }
}
