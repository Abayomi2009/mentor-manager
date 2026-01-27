package org.example;
import java.util.Scanner;

public class LoginPage {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== MENTOR–STUDENT SESSION MANAGER =====");
        System.out.println("1. Admin");
        System.out.println("2. Mentor");
        System.out.println("3. Student");
        System.out.print("Select Role: ");

        int role = sc.nextInt();
        sc.nextLine();

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        if (authenticate(role, username, password)) {
            System.out.println("\nLogin successful ✅");

            switch (role) {
                case 1 -> AdminDashboard.show();
                case 2 -> MentorDashboard.show(username);
                case 3 -> StudentDashboard.show(username);
            }
        } else {
            System.out.println("\nInvalid login ❌");
        }

        sc.close();
    }

    static boolean authenticate(int role, String user, String pass) {
        return (role == 1 && user.equals("admin") && pass.equals("admin123")) ||
                (role == 2 && user.equals("mentor1") && pass.equals("mentor123")) ||
                (role == 3 && user.equals("student1") && pass.equals("student123"));
    }
}
