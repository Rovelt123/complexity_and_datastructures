package app.TimeTest;

public abstract class TimeTest {

    public final void run(String title, int repetitions) {
        long startTime = System.nanoTime();
        for (int i = 1; i <= repetitions; i++) {
            operation(i);
        }
        long endTime = System.nanoTime();

        System.out.println(title);
        System.out.println(endTime - startTime);
    }

    protected abstract void operation(int i);
}
