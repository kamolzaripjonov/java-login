import Panel.AdminPanel;
import Panel.UserPanel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Username kiriting");
        String username = scanner.next();
        if (username.equals("admin")) {
            System.out.println("Password kiriting");
            String password = scanner.next();
            if (password.equals("admin123")) {
                System.out.println("Salom hush kelibsiz! " + username);
                AdminPanel.adminPanel(scanner);
            }
        } else {
            System.out.println("Salom hush kelibsiz! " + username);
            UserPanel.userPanel(scanner);
        }
    }
}