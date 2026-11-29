public class Calculator {
    public int add(int a, int b){
        return a + b;
    }
    public int dif(int a, int b){
        return Math.abs(a - b);
    }
    public int div(int a, int b){
        return a / b;
    }
    public int times(int a, int b){
        return a * b;
    }
    public int solver(){
        // 52
        return add(5, 5) - dif(3, 5) + times(2, 19) + div(12, 2);

    }
}
