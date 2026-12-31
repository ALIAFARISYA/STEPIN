
package umt.stepin.util;

import umt.stepin.dao.UserDAO;

public class TestAdminPassword {

    public static void main(String[] args) throws Exception {

        String email = "admin@stepin.com";
        String password = "Admin@12345";

        UserDAO dao = new UserDAO();

        int[] result = dao.login(email, password);

        System.out.println("========================");
        System.out.println("STEPIN ADMIN LOGIN TEST");
        System.out.println("========================");

        if (result != null) {

            System.out.println("DAO LOGIN SUCCESS: YES");
            System.out.println("USER ID: " + result[0]);
            System.out.println("ROLE NUMBER: " + result[1]);

            if (result[1] == 3) {
                System.out.println("ROLE: Administrator");
            } else {
                System.out.println("ROLE: NOT ADMINISTRATOR");
            }

        } else {

            System.out.println("DAO LOGIN SUCCESS: NO");
            System.out.println("Email or password is invalid.");
        }

        System.out.println("========================");
    }
}
