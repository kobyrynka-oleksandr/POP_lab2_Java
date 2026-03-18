public class Main {
    public static void main(String[] args) {
        int dim = 1_000_000_000;
        int threadNum = 12;

        ArrMin arrMin = new ArrMin(dim, threadNum);

        System.out.printf("Масив ініціалізовано. Розмір: %d, Потоків: %d %n",
                dim, threadNum);

        var result = arrMin.threadMin();
        System.out.printf("Мінімальний елемент: %d (індекс: %d)",
                result.minValue, result.minIndex);
    }
}
