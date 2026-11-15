package app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

public class ListVSHash {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> hashSet = new HashSet<>();


        for (int i = 1; i <= 500000; i++) {
            list.add(i);
            hashSet.add(i);
        }
        //compareGetFirst(list, hashSet);
        //compareGetLast(list, hashSet);
        compareGetNullValue(list, hashSet);
    }



    public static void compareGetFirst(ArrayList<Integer> list, HashSet<Integer> hashSet) {
        int repetitions = 10000;
        long listStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            list.contains(1);
        }
        long listEndTime = System.nanoTime();
        long hashedStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            hashSet.contains(1);
        }
        long hashedEndTime = System.nanoTime();

        System.out.println("List time:");
        System.out.println(listEndTime - listStartTime);
        System.out.println("Hashed list time:");
        System.out.println(hashedEndTime - hashedStartTime);
    }



    public static void compareGetLast(ArrayList<Integer> list, HashSet<Integer> hashSet) {
        int repetitions = 10000;
        long listStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            list.contains(500000);
        }
        long listEndTime = System.nanoTime();
        long hashedStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            hashSet.contains(500000);
        }
        long hashedEndTime = System.nanoTime();

        System.out.println("List time:");
        System.out.println(listEndTime - listStartTime);
        System.out.println("Hashed list time:");
        System.out.println(hashedEndTime - hashedStartTime);
    }



    public static void compareGetNullValue(ArrayList<Integer> list, HashSet<Integer> hashSet) {
        int repetitions = 10000;
        long listStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            list.contains(999999);
        }
        long listEndTime = System.nanoTime();
        long hashedStartTime = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            hashSet.contains(999999);
        }
        long hashedEndTime = System.nanoTime();

        System.out.println("List time:");
        System.out.println(listEndTime - listStartTime);
        System.out.println("Hashed list time:");
        System.out.println(hashedEndTime - hashedStartTime);
    }
}


