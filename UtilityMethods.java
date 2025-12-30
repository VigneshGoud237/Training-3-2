public class UtilityMethods {

    static int largest(int a, int b) {
        return (a > b) ? a : b;
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static int factorial(int n) {
        int fact = 1;
        for(int i = 1; i <= n; i++)
            fact *= i;
        return fact;
    }

    static boolean isPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return s.equalsIgnoreCase(rev);
    }

    static int sumDigits(int n) {
        int sum = 0;
        while(n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Largest: " + largest(10, 20));
        System.out.println(isEven(7) ? "Even" : "Odd");
        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println(isPalindrome("Madam") ? "Palindrome" : "Not Palindrome");
        System.out.println("Sum of digits: " + sumDigits(1234));
    }
}
