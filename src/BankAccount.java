public class BankAccount
{
    String account;
    double balance;

    /**
     * Initialise un compte bancaire.
     *
     * @param account Numéro du compte
     * @param balance Solde initial du compte
     */
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }
}