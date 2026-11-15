package app;

import java.util.HashSet;
import java.util.TreeSet;

public class Comparable {
    private static final int repetitions = 10000;
    public static void main(String[] args) {
        TreeSet<Entity> treeSet = new TreeSet<>();
        HashSet<Entity> hashSet = new HashSet<>();


        for (int i = 1; i <= 500000; i++) {
            treeSet.add(new Entity(i));
            hashSet.add(new Entity(i));
        }

        //compareAdd(treeSet, hashSet);
        compareFind(treeSet, hashSet);
        //compareRemove(treeSet, hashSet);
    }

    public static void compareAdd(TreeSet<Entity> treeSet, HashSet<Entity> hashSet) {
        long treeSetStartTime = System.nanoTime();
        for (int i = 1; i <= repetitions; i++) {
            treeSet.add(new Entity(500000 + i));
        }
        long treeSetEndTime = System.nanoTime();
        long hashSetStartTime = System.nanoTime();
        for (int i = 1; i <= repetitions; i++) {
            hashSet.add(new Entity(500000 + i));
        }
        long hashSetEndTime = System.nanoTime();

        long treeSetTime = (treeSetEndTime - treeSetStartTime);
        long hashSetTime = (hashSetEndTime - hashSetStartTime);

        System.out.println("Tree time: " + treeSetTime);
        System.out.println("Hash time: " + hashSetTime);
    }


    public static void compareFind(TreeSet<Entity> treeSet, HashSet<Entity> hashSet) {
        long treeSetStartTime = System.nanoTime();
        for (int i = 1; i <= repetitions; i++) {
            treeSet.contains(new Entity(i));
        }
        long treeSetEndTime = System.nanoTime();
        long hashSetStartTime = System.nanoTime();
        for (int i = 1; i <= repetitions; i++) {
            hashSet.contains(new Entity(i));
        }
        long hashSetEndTime = System.nanoTime();

        long treeSetTime = (treeSetEndTime - treeSetStartTime);
        long hashSetTime = (hashSetEndTime - hashSetStartTime);

        System.out.println("Tree time: " + treeSetTime);
        System.out.println("Hash time: " + hashSetTime);
    }


    public static void compareRemove(TreeSet<Entity> treeSet, HashSet<Entity> hashSet) {
        long treeSetStartTime = System.nanoTime();
        for (int i = 1; i <= repetitions; i++) {
            treeSet.remove(new Entity(i));
        }
        long treeSetEndTime = System.nanoTime();
        long hashSetStartTime = System.nanoTime();
        for (int i = 1; i <= repetitions; i++) {
            hashSet.remove(new Entity(i));
        }
        long hashSetEndTime = System.nanoTime();

        long treeSetTime = (treeSetEndTime - treeSetStartTime);
        long hashSetTime = (hashSetEndTime - hashSetStartTime);

        System.out.println("Tree time: " + treeSetTime);
        System.out.println("Hash time: " + hashSetTime);
    }

}


