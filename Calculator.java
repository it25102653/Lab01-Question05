public class Calculator {
    public int add(int a, int b) {

        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return a = a * a;
    }


    public static void main(String[] args) {

        Calculator calc = new Calculator();

        int ans1 = calc.square(calc.add(calc.multiply(3, 4), calc.multiply(5, 7)));
        int ans2 = calc.add(calc.square(calc.add(4, 7)), calc.square(calc.add(8, 3)));
        System.out.println("(3*4+5*7)^2 = " + ans1);
        System.out.println("(4+7)^2 + (8+3)^2 = " + ans2);

    }
}

