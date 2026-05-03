package oopconcepts.bankapp.userinformation;

public class SavingAccount extends Account{

    /* Record both user and account instances on both class databases.
   Furthermore, initialize the initial deposit. */

    public SavingAccount(User user, double initialDeposit) {
        super(user);
        setBalance(initialDeposit);
        user.addSavingAccount(this);
    }

    // Add user profile to both user & account instances for checking account
    @Override
    public void addUser(User user) {
        getUserList().add(user);
        user.addSavingAccount(this);
    }

}
