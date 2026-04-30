class Bank{
    static double balance=5000;

    public void withdraw(double amount){
        if(amount<=0){
            throw new RuntimeException("Invalid withdraw");
        }
        if(amount>balance){
            throw new RuntimeException("Insufficient balance");
        }
        balance=balance-amount;
        System.out.println("Withdraw amount : "+amount);
        System.out.println("total balance : "+balance);
    }

     public void deposit(double amount){
        if(amount<=0){
            throw new RuntimeException("Invalid deposit");
        }
        balance=balance+amount;
        System.out.println("deposited amount : "+amount);
        System.out.println("total balance : "+balance);
    }
}
public class Try_Catch_Throw1{
    public static void main(String[] args){
        Bank b=new Bank();
        try{
            b.deposit(2000);
            b.deposit(3000);
            b.withdraw(10000);
            b.deposit(0);
        }catch(Exception e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}