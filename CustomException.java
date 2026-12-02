public class CustomException {
   public static void main(String[] args) {
    BankAccount obj = new BankAccount();
    try {
        obj.withdraw(6000);
    } catch (InsufficientBalanceException e) {
        System.out.println(e.getMessage());
    }
   }}

class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}

class BankAccount{
private double balance = 5000;
    public void withdraw(double amount)
    throws InsufficientBalanceException{
        if (amount<=0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
            
        }
        if (amount>balance) {
            throw new InsufficientBalanceException("Insufficient balance. Available: "+balance);
        }
        balance-=amount;
        System.out.println("Withdrawal Successful. Balance Available: "+balance);
    }
    
}
