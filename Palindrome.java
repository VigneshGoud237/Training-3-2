public class Palindrome {
    static boolean isPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return s.equalsIgnoreCase(rev);
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Madam") ? "Palindrome" : "Not Palindrome");
    }
}
