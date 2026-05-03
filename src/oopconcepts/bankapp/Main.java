package oopconcepts.bankapp;

import oopconcepts.bankapp.userinformation.Account;
import oopconcepts.bankapp.userinformation.CheckingAccount;
import oopconcepts.bankapp.userinformation.User;

public class Main {
    public static void main(String[] args) {
    User sHa = new User("John", "Doe", 20, 123491321,
            "1234 S Testing St");

    Account primary1 = new CheckingAccount(sHa, 50.00);
    System.out.println(primary1.getBalance());

        User janeDoe = new User("Jane", "Doe", 23, 123121349,
                "2122 E Evanston St");

        primary1.addUser(janeDoe);

        System.out.println(primary1.getUserList());

        System.out.println(janeDoe.getCheckingAccounts());


    }

}
