package kiss;

public class NumberProcessor {

    public void processNumbers(int[] numbers) {
        if (numbers == null) return;

        for (int n : numbers) {
            if (n > 0) {
                System.out.println(n);
            }
        }
    }
}
