
public class BankAcc{
    private String accountholder;
    private double balance;

    //constructor
    public BankAcc(String accountholder,double initialbalance){
        if(initialbalance<0){
            throw new IllegalArgumentException("Balance can't be a negative number!");
        }
        this.accountholder=accountholder;
        this.balance=initialbalance;
    }

    //getters
    public double getbalance(){
        return balance;
    }

    public String getaccountholder(){
        return accountholder;
    }

    //methods
    public double withdraw(double amounttowithdraw){
        if(balance>amounttowithdraw){
            balance=balance-amounttowithdraw;
        }
        else{
            throw new IllegalArgumentException("You don't have enough money in your account");
        }
        return balance;
    }

    public double deposit(double amounttodeposit){
        if(amounttodeposit>0){
            balance=balance+amounttodeposit;
        }
        else{
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        return balance;
    }
}