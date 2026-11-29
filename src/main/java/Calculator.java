public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int dif(int a, int b) {
        return a - b;
    }

    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    public int times(int a, int b) {
        return a * b;
    }

    public int solver() {
        // (2 + 3) * (10 - 4) / 3  =  5 * 6 / 3  =  10
        int sum = add(2, 3);
        int diff = dif(10, 4);
        int product = times(sum, diff);
        return div(product, 3);
    }
}
