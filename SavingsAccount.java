import java.util.*;

import javax.swing.text.BadLocationException;

interface LoanService{
    void applyLoan(double amount);
}

abstract class BankAccount{
    private int accountNumber;
    private String holdername;
    protected double balance;
    private String email;

    public BankAccount(int accountNumber,String holdername,double balance,String email){
       this.accountNumber=accountNumber;
       this.holdername=holdername;
       this.balance=balance;
       this.email=email;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public void deposit(double amount){
        if (amount>0) {
            balance += amount;
            System.out.println("Amount Deposited:"+amount);
        }
    }
    public void withdraw(double amount) {
        if (amount<=balance) {
            balance-=amount;
            System.out.println("Amount withdrawn: "+amount);
        }
        else{
            System.out.println("insufficient balance");
        }
    } 
    public void showdetails() {
        System.out.println("Account holder name:"+holdername);
        System.out.println("account number:"+accountNumber);
        System.out.println("email:"+email);
        System.out.println("Balance:"+balance);
    }
    abstract void CalculateInterest();
}

 class SavingsAccount extends BankAccount{
    private double interestRate = 5.0;

    public SavingsAccount(int accNo,String name,double balance,String email) {
        super(accNo,name,balance,email);
    }
    @Override
    void CalculateInterest(){
        double interst= balance * interestRate / 100;
        System.out.println("Interest:"+ interst);
    }

}

class CurrentAccount extends BankAccount{
    private double overdraftLimit=10000;

    public CurrentAccount(int accNo,String name,double balance,String email) {
        super(accNo,name,balance,email);
    }
    @Override
    public void withdraw(double amount) {
        if(amount<=balance+overdraftLimit) {
            balance-=amount;
            System.out.println("Amount withdrawn:"+amount);
        }
        else{
            System.out.println("overdraft limit exceeded.");
        }
    }
    @Override
    void CalculateInterest() {
        System.out.println("no interest rate for current account");
    }
}
class BankingApp{
    static ArrayList<BackAccount> accounts = new ArrayList();
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        while(true){
            System.out.println("====BANK MENU====");
            System.out.println("1. create account");
            System.out.println("2. deposit");
            System.out.println("3. withdraw");
            System.out.println("4. show details");
            System.out.println("5. apply interest");
            System.out.println("6. exit");
            
            int choice = sc.nextInt();
            
            switch(choice){
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    showAccount();
                    break;
                case 5:
                    applyInterest();
                    break;
                case 6:
                    System.out.println("exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
            
        }
    }
    static void createAccount() {
        System.out.println("1. Savings Account");
        System.out.println("1. Current Account");
        int type=sc.nextInt();

        System.out.println("Enter Account Number:");
        int accNo=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name");
        String name=sc.nextLine();

        System.out.println("email") ;
        String email=sc.nextLine();
        if(!email.matches("[a-zA-Z0-9+_.-]@[a-zA-Z0-9.-]+$")) {
            System.out.println("invalid email format");
            return;
        }

        System.out.println("enter balance");
        double balance=sc.nextDouble();

        if(type = 1) {
            accounts.add(new SavingsAccount(accNo,name,balance,email));
        }
        else{
            accounts.add(new CurrentAccount(accNo,name,balance,email));
        }
        System.out.println("account created successfully");
    }
    static BankAccount findaccount(int accNo) {
        for(BankAccount account:accounts) {
            if(account.getAccountNumber()==accNo){
                return account;
            }
        }
        return null;
}
static void deposit(){
    System.out.println("enter account number");
    int accNo=sc.nextInt();
    BankAccount account=findaccount(accNo);
    if(account==null) {
        System.out.println("account not found");
        return;
    }
    System.out.println("enter amount:");
    double amount=sc.nextDouble();
    account.deposit(amount);
    System.out.println("amount deposited successfully");

}
static void withdraw(){
    System.out.println("Enter account number:");
    int accNo=sc.nextInt();
    BankAccount account=findaccount(accNo);
    if(account!=null){
        System.out.println("enter amount");
        double amount=sc.nextDouble();
        account.withdraw(amount);
        System.out.println("amount withdrawn successfully");

    }
    else{
        System.out.println("account not found");
    }
}



}
