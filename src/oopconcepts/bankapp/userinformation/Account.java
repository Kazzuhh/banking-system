package oopconcepts.bankapp.userinformation;

import java.util.ArrayList;

public class Account {

    // Account fields
    final private ArrayList<User> users;
    private double balance;

    // Initialize constructor, adds user to the account instance.
    public Account(User user) {
        this.users = new ArrayList<>();
        users.add(user);
    }

    public void setBalance(double balance) {
        if(balance < 0) {
            throw new IllegalArgumentException("Deposit must be a positive double");
        }
        this.balance += balance;
    }

    public double getBalance() {
        return this.balance;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public ArrayList<User> getUserList() {
        return users;
    }
}
