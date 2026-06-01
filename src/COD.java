public class COD extends BankAccount {
    double limit;

    public COD(String account, double balance, double limit) {
        super(account, balance); // Appel du constructeur de la classe parente.
        this.limit = limit;
    }
}