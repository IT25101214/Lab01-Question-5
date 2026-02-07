public class Calculator {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {

        
        int math1 = Calculator.square(Calculator.add(Calculator.multiply(3, 4),Calculator.multiply(5, 7)));

        int math2 = Calculator.add(Calculator.square(Calculator.add(4, 7)),Calculator.square(Calculator.add(8, 3)));

        System.out.println("(3*4+5*7)^2 : " + math1);
        System.out.println("(4+7)^2+(8+3)^2 : " + math2);
    }
}
