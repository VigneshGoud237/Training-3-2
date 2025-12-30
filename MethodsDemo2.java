
public class MethodsDemo2 {

    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double d1, double d2) {
        return d1 + d2;
    }

    public static void main(String[] args) {

        System.out.println("Sum of two integers: " + add(10, 20));
        System.out.println("Sum of three integers: " + add(10, 20, 30));
        System.out.println("Sum of two doubles: " + add(5.5, 4.5));
    }
}
