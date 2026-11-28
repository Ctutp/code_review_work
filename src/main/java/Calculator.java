public class Calculator {

    public int add(int a, int b){
        return a + b;
    }

    public int dif(int a, int b){
        return a - b;
    }

    public int div(int a, int b){
        if (b == 0) {
            throw new IllegalArgumentException("На ноль делить нельзя!");
        }
        return a / b;
    }

    public int times(int a, int b){
        return a * b;
    }

    public int solver(int rightSide, int leftConst, int multiplier){
        int step1 = dif(rightSide, leftConst);
        return div(step1, multiplier);
    }
}