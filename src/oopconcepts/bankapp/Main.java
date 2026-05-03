package oopconcepts.bankapp;

import oopconcepts.bankapp.userinformation.Account;
import oopconcepts.bankapp.userinformation.CheckingAccount;
import oopconcepts.bankapp.userinformation.User;

public class Main {
    public static void main(String[] args) {
    User sHa = new User("Su", "Ha", 20, 123491321,
            "2326 S Cranbrook St");

    Account primary1 = new CheckingAccount(sHa, 50.00);
    System.out.println(primary1.getBalance());

        User vHernandez = new User("Victoria", "Hernandez", 23, 123121349,
                "2122 E Evanston St");

        primary1.addUser(vHernandez);

        System.out.println(primary1.getUserList());

        System.out.println(vHernandez.getCheckingAccounts());


    }

}
