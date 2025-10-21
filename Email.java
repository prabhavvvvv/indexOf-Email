import java.util.Scanner;

public class Email {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String emailInput = scanner.nextLine();
        int dotIndex = emailInput.indexOf(".");
        int atSymbolIndex = emailInput.indexOf("@");
        System.out.println(dotIndex);
        System.out.println(atSymbolIndex);

    }
}
