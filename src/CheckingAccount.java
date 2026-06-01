public class CheckingAccount extends BankAccount {

    double limit;

    public CheckingAccount(String account, double balance, double limit) {
        super(account, balance); // Appel du constructeur du parent.
        this.limit = limit;
    }
}
