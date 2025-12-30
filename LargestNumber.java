public class LargestNumber {
    static int largest(int a, int b) {
        return (a > b) ? a : b;
    }

    public static void main(String[] args) {
        System.out.println("Largest: " + largest(10, 20));
    }
}
