import java.util.Random;

public class ArrMin {
    private final int dim;
    private final int threadNum;
    public final int[] arr;

    public ArrMin(int dim, int threadNum) {
        this.dim = dim;
        this.threadNum = threadNum;
        this.arr = new int[dim];

        Random rand = new Random();
        for (int i = 0; i < dim; i++) {
            arr[i] = i;
        }
        int randomIndex = rand.nextInt(dim);
        arr[randomIndex] = -rand.nextInt(9000) - 1000;
    }

    public static class MinResult {
        public final int minValue;
        public final int minIndex;
        public MinResult(int minValue, int minIndex) {
            this.minValue = minValue;
            this.minIndex = minIndex;
        }
    }

    private int globalMinValue = Integer.MAX_VALUE;
    private int globalMinIndex = -1;
    private int threadCount = 0;

    public synchronized void collectMin(MinResult localMin) {
        if (localMin.minValue < globalMinValue) {
            globalMinValue = localMin.minValue;
            globalMinIndex = localMin.minIndex;
        }
    }

    public synchronized void incThreadCount() {
        threadCount++;
        notify();
    }

    private synchronized MinResult getGlobalMin() {
        while (threadCount < threadNum) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return new MinResult(globalMinValue, globalMinIndex);
    }

    public MinResult threadMin() {
        MinThread[] threads = new MinThread[threadNum];
        int partSize = dim / threadNum;

        for (int i = 0; i < threadNum; i++) {
            int startIndex = i * partSize;
            int finishIndex = (i == threadNum - 1) ? dim : (i + 1) * partSize;
            threads[i] = new MinThread(startIndex, finishIndex, this);
            threads[i].start();
        }

        return getGlobalMin();
    }
}
