package umt.stepin.util;

public class GenerateAdminPassword {

    public static void main(String[] args) throws Exception {

        String password = "Admin@12345";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        System.out.println("Generated Password Hash:");
        System.out.println(hashedPassword);
    }
}