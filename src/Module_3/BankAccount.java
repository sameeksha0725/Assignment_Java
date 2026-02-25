package Module_3;

public class BankAccount {

    private String acc;
    private double bal;
    public BankAccount(String a, double b) {
        acc = a;
        bal = b;
    }
    public void deposit(double amt) {
        bal += amt;
    }
    public void withdraw(double amt) {
        if (amt <= bal)
            bal -= amt;
    }
    public double getBal() {
        return bal;
    }
    public static void main(String[] args) {
        BankAccount b = new BankAccount("101", 1000);
        b.deposit(500);
        b.withdraw(200);
        System.out.println("Balance: " + b.getBal());
    }
}
