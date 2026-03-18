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

    public synchronized void collectMin(int localMinValue, int localMinIndex) {
        if (localMinValue < globalMinValue) {
            globalMinValue = localMinValue;
            globalMinIndex = localMinIndex;
        }
    }

    private int globalMinValue = Integer.MAX_VALUE;
    private int globalMinIndex = -1;
    private int threadCount = 0;

    public synchronized void incThreadCount() {
        threadCount++;
        notify();
    }

    private synchronized int[] getGlobalMin() {
        while (threadCount < threadNum) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return new int[]{globalMinValue, globalMinIndex};
    }

    public int[] threadMin() {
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
