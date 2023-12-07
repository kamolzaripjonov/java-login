package Panel;

import java.util.Scanner;

public class UserPanel {
    public static void userPanel(Scanner scanner){
        System.out.println("Ismingizni kiriting");
        String name = scanner.next();
        System.out.println("Familiyangizni kiriting");
        String surname = scanner.next();
        System.out.println("Tug'ilgan sanani kiriting (kun/oy/yil)");
        String age = scanner.next();
        System.out.println("Qiziqishlar haqida ma'lumot bering");
        String description = scanner.next();
        System.out.println("Git Hub usernameni kiriting");
        String github = scanner.next();
        System.out.println("Instagram usernameni kiriting");
        String instagram = scanner.next();
        System.out.println("Telegram usernameni kiriting");
        String telegram = scanner.next();

        System.out.println("\n \n Salom hush kelibsiz!" + "\n \n");
        System.out.println("Ism: " + name);
        System.out.println("Familiyang: " + surname);
        System.out.println("Tug'ilgan: " + age);
        System.out.println("Qiziqishlar: " + description);
        System.out.println("Git Hub: @" + github);
        System.out.println("Instagram: @" + instagram);
        System.out.println("Telegram: @" + telegram);
    }
}
