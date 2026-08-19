
public class BankAccount {
  String AccountNumber;
  double balance;
  void deposit(double amount){
    balance +=amount;
    System.out.println("Deposited"+ amount);

  }
  void withdraw(double amount){
    if(amount>balance){
      System.out.println("Insufficient Funds");
    }else{
      balance-=amount;
      System.out.println("Withdraw:"+ amount);
    }
  }
  void displaybalance(){
    System.out.println("Account Number:"+ AccountNumber);
    System.out.println("Current Balance:"+ balance);
  }
  public static void main(String[]args){
    BankAccount ac=new BankAccount();
    ac.AccountNumber="140000567865409";
    ac.balance=10000.000;
    ac.deposit(5000);
    ac.withdraw(2500);
    ac.displaybalance();

  }
  
}
