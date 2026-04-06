import accounts.Accounts;
import accounts.SingUp;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        accountAsk();

    }
    public static void accountAsk() {
        while (true){
            System.out.println("1- Sign up");
            System.out.println("2- Sign in");

            System.out.println("pls choose number from 1 : 2");
            int number = sc.nextInt();
            if (number == 1){
                System.out.println("Enter your phoneNumber");
                String phoneNumber = sc.next();
                System.out.println("Enter your Email");
                String email = sc.next();
                System.out.println("Enter password");
                String password = sc.next();
                Accounts singUp = new Accounts(password,email,phoneNumber);
                Accounts.accounts.add(singUp);
                System.out.println("success");
                break;
            } else if (number == 2) {
                System.out.println("Enter email");
                String email = sc.next();
                System.out.println("Enter phoneNumber");
                String phone = sc.next();
                System.out.println("Enter password");
                String pass = sc.next();
                Accounts accounts = new Accounts(pass,email,phone);
                if (Accounts.accounts.contains(accounts)){
                    System.out.println("sign in is success");
                }else {
                    System.out.println("please Enter correct information");
                }
                break;
            }else {
                System.out.println("please Enter 1 or 2");
            }

        }
    }
}