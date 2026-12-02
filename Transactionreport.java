package reports;
import transaction.*;
public class Transactionreport{
public void generaterep(Account a)
{
System.out.println("----Transaction report----");
System.out.println("account number:"+a.getaccum()); 
System.out.println("balance:"+a.getbalance());
}}
