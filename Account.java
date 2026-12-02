package transaction;
public class Account{
public int accountnumber;
public double balance;
public Account(int acc,double bal)
{
accountnumber=acc;
balance=bal;
}
public void deposit(double amount)
{
balance=balance+amount;
System.out.println("deposited amount:"+amount);
}
public void withdraw(double amount)
{
if(amount<=balance)
{
balance-=amount;
System.out.println("withdrawl amount:"+amount);
}
else
System.out.println("insuficient balance");
}
public double getbalance(){return balance;}
public int getaccum(){return accountnumber;} 
}