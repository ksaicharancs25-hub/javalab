import transaction.Account;
import reports.Transactionreport;
public class Main{
public static void main(String args[]){
Account a=new Account(101,5000);
System.out.println("inital balance:"+a.getbalance());
a.deposit(1000);
a.withdraw(500);
Transactionreport r=new Transactionreport();
r.generaterep(a);
}}