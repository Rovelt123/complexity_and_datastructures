package app;

import app.TimeTest.TimeTest;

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
        new TimeTest() {
            protected void operation(int i) {
                treeSet.add(new Entity(500000 + i));
            }
        }.run("Tree time:", repetitions);

        new TimeTest() {
            protected void operation(int i) {
                hashSet.add(new Entity(500000 + i));
            }
        }.run("Hash time:", repetitions);
    }


    public static void compareFind(TreeSet<Entity> treeSet, HashSet<Entity> hashSet) {
        new TimeTest() {
            protected void operation(int i) {
                treeSet.contains(new Entity(i));
            }
        }.run("Tree time:", repetitions);

        new TimeTest() {
            protected void operation(int i) {
                hashSet.contains(new Entity(i));
            }
        }.run("Hash time:", repetitions);
    }


    public static void compareRemove(TreeSet<Entity> treeSet, HashSet<Entity> hashSet) {
        new TimeTest() {
            protected void operation(int i) {
                treeSet.remove(new Entity(i));
            }
        }.run("Tree time:", repetitions);

        new TimeTest() {
            protected void operation(int i) {
                hashSet.remove(new Entity(i));
            }
        }.run("Hash time:", repetitions);
    }

}
