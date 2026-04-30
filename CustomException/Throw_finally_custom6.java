//must use throws with throw throws declare in methods
// You can use try-catch anywhere in Java:

// inside main() ✅
// inside any method ✅
// inside constructors ✅
class InvalidAmountException extends Exception{
    InvalidAmountException(String msg){
        super(msg);
    }
}

class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String msg){
        super(msg);
    }
}
class ATM{
    static double balance=5000;

    public void withdraw(double amount)throws InsufficientBalanceException,InvalidAmountException{
        if(amount<=0){
            throw new InvalidAmountException("invalid amount");
        }
        if(amount>balance){
            throw new InsufficientBalanceException("Insufficient balance");

        }
        balance=balance-amount;
        System.out.println("balance : "+balance);
        System.out.println("withdrawl amount : "+amount);
    }

    public void deposit(double amount)throws InsufficientBalanceException,InvalidAmountException{
        if(amount<=0){
            throw new InvalidAmountException("invalid amount");
        }
        
        balance=balance+amount;
        System.out.println("balance : "+balance);
        System.out.println("deposited amount : "+amount);
    }

}
public class Throw_finally_custom6{
    public static void main(String[] args){
        ATM a1=new ATM();
        try{
            a1.deposit(2000);
            a1.deposit(0);
            a1.withdraw(2000);
        }catch(InsufficientBalanceException e){
            System.out.println("Error : "+e.getMessage());
        }
        catch(InvalidAmountException e){
            System.out.println("Error : "+e.getMessage());
        }finally{
            System.out.println("Thank you for transaction");
        }
    }
}

//without throws
/*class ATM {
    static double balance = 5000;

    public void withdraw(double amount) {
        try {
            if (amount <= 0) {
                throw new InvalidAmountException("invalid amount");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient balance");
            }

            balance = balance - amount;
            System.out.println("balance : " + balance);
            System.out.println("withdrawal amount : " + amount);

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public void deposit(double amount) {
        try {
            if (amount <= 0) {
                throw new InvalidAmountException("invalid amount");
            }

            balance = balance + amount;
            System.out.println("balance : " + balance);
            System.out.println("deposited amount : " + amount);

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
public class Throw_finally_custom{
public static void main(String[] args) {
    ATM a1 = new ATM();

    a1.deposit(2000);
    a1.deposit(0);
    a1.withdraw(2000);

    System.out.println("Thank you for transaction");
}
    }