public class Calculator {
    public int add(int a, int b){
        return a+b;
    }
    public int dif(int a, int b){
        return a - b;
    }


    public int div(int a, int b){
        return a/b;
    }
    public int times(int a, int b){
        return a*b;
    }
    public int solver(){
        return add(7,7) - dif(3,2) +div(12,3) + times(10,5);
    }
}
