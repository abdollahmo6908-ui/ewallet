package accounts;

import java.util.ArrayList;

public class Accounts {
    protected String password ;
    protected String email ;
    protected String phoneNumber ;
    public static ArrayList<Accounts> accounts = new ArrayList<>();

    public Accounts(String password, String email, String phoneNumber) {
        this.password = password;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.startsWith("+20")&& phoneNumber.length() == 11){
            this.phoneNumber = phoneNumber;
        }else {
            System.out.println("Enter avail number");
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.contains("@")){
            this.email = email;
        }
    }
}
