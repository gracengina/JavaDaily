public class Main {
    public static void main(String[] args) {
        BankAcc bankacc=new BankAcc("Grace", 1000);
        bankacc.deposit(200);
        bankacc.withdraw(1500);
        bankacc.getbalance();
    }
    
}
