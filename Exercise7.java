import java.util.Scanner;
public class Exercise7{
    public static String reverse(String str) {
        StringBuilder rev = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            rev.append(str.charAt(i));
        }
        return rev.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter strin: ");
        String input = sc.nextLine();
        String res = reverse(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + res);

        sc.close();
    }
}