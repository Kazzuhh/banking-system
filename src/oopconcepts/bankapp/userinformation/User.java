package oopconcepts.bankapp.userinformation;
import java.util.ArrayList;

// Full-stack banking simulation program

public class User {

    // Customer information fields
    private String firstName;
    private String lastName;
    private int age;
    private int ssn;
    private String fullAddress;

    // Customer accounts
    final private ArrayList<Account> checkingAccounts;
    final private ArrayList<Account> savingAccounts;

    // Create customer profile
@SuppressWarnings("unused")
    public User(String firstName, String lastName, int age, int ssn, String fullAddress) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.ssn = ssn;
        this.fullAddress = fullAddress;

        checkingAccounts = new ArrayList<>();
        savingAccounts = new ArrayList<>();
    }

    // Add checking account
    void addCheckingAccount(Account account) {
        checkingAccounts.add(account);
    }

    // Add savings account
    void addSavingAccount(Account account) {
        savingAccounts.add(account);
    }

    public ArrayList<Account> getCheckingAccounts() {
        return checkingAccounts;
    }

    public ArrayList<Account> getSavingAccountsAccounts() {
        return checkingAccounts;
    }

    // Get methods to query customer database.
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public int getSsn() {
        return ssn;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    // Set methods to process customer information changes

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSsn(int ssn) {
        this.ssn = ssn;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }
}
