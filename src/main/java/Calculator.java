public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    public int dif(int a, int b) {
        return a - b;
    }
    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }
    public int times(int a, int b) {
        return a * b;
    }

    // Привет!
    public int solver() {
        // 100 / 4 + 8 * 3 - 5 = 25 + 24 - 5 = 44
        int a = div(100, 4);       // 25
        int b = times(8, 3);       // 24
        int c = add(a, b);         // 49
        return dif(c, 5);          // 44
    }
    public int solverOther() {
        // (10 + 5) ^ 2 - 10 / 2 = 25
        int first = add(10, 5);
        int second = times(sum, 2);
        int third = div(10, 2);
        return dif(product, quotient);
    }  
}
