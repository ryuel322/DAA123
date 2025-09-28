package mertics;

public class metrics {
    public long comparisons;
    public long movements;
    public int maxDepth;
    public int currentDepth;
    public long startTime;

    public void startTimer() {
        startTime = System.nanoTime();
    }

    public long getElapsedTime() {
        return System.nanoTime() - startTime;
    }

    public void enterRecursion() {
        currentDepth++;
        if (currentDepth > maxDepth) {
            maxDepth = currentDepth;
        }
    }

    public void exitRecursion() {
        currentDepth--;
    }

    public void reset() {
        comparisons = 0;
        movements = 0;
        maxDepth = 0;
        currentDepth = 0;
    }

    public void printResults(int n) {
        System.out.println("n = " + n);
        System.out.println("time (n): " + getElapsedTime());
        System.out.println("comparisons: " + comparisons);
        System.out.println("movement: " + movements);
        System.out.println("max depth: " + maxDepth);
        System.out.println(" O(log n): " + (int)(Math.log(n) / Math.log(2)));
        System.out.println("---");
    }
}