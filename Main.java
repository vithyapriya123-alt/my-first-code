import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter number of characters to display: ");
        int n = sc.nextInt();

        // Check length to avoid error
        if (n <= username.length()) {
            String shortName = username.substring(0, n);
            System.out.println("Displayed username: " + shortName);
        } else {
            System.out.println("Number exceeds username length");
        }

        sc.close();
    }
}