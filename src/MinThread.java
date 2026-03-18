public class MinThread extends Thread {
    private final int startIndex;
    private final int finishIndex;
    private final ArrMin arrMin;

    public MinThread(int startIndex, int finishIndex, ArrMin arrMin) {
        this.startIndex = startIndex;
        this.finishIndex = finishIndex;
        this.arrMin = arrMin;
    }

    @Override
    public void run() {
        int minValue = Integer.MAX_VALUE;
        int minIndex = startIndex;

        for (int i = startIndex; i < finishIndex; i++) {
            if (arrMin.arr[i] < minValue) {
                minValue = arrMin.arr[i];
                minIndex = i;
            }
        }

        arrMin.collectMin(new ArrMin.MinResult(minValue, minIndex));
        arrMin.incThreadCount();
    }
}
