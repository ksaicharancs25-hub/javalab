class Busreservation{
int seat=1;
void bookseat(String name){
if(seat>0){
try{
Thread.sleep(1000);
}
catch (InterruptedException e)
{
System.out.println(e);
}
seat--;
System.out.println(name+"seat reserved successfully");
}
else{
System.out.println(name+"seat not available");
}
synchronized void safebook(String name){
bookseat(name);
}}
class Bus{
public static void main(String args[]) throws InterruptedException{
Busreservaton b1=new Busreseravtion();
System.out.println("without synchronzation");
Thread t1=new Thread(()->b1.bookseat("c1"));
Thread t2=new Thread(()->b1.bookseat("c2"));
t1.start();
t2.start();
t1.join();
t2.join();
System.out.println("Remaining seats:"+b1.seat);
Busreservaton b2=new Busreseravtion();
System.out.println("with synchronzation");
Thread t3=new Thread(()->b2.bookseat("c1"));
Thread t4=new Thread(()->b2.bookseat("c2"));
t3.start();
t4.start();
t3.join();
t4.join();
System.out.println("Remaining seats:"+b2.seat);
}}



 
