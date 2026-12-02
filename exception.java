import java.util.Scanner;
class Seatalreadybookedexception extends Exception{
Seatalreadybookedexception(String msg)
{
super(msg);
}}
class Reservation{
boolean seats[]={true,true,false};
void reserveseat(int seatno) throws Seatalreadybookedexception
{
if(seatno<1||seatno>5)
{
throw new IllegalArgumentException("Invalid Seat Number");
}
if(seats[seatno])
{
throw new Seatalreadybookedexception("seat already booked");
}
seats[seatno]=true;
System.out.println("seat"+seatno+"reserved successfully");
}}
class reserve{
public static void main(String[] args){
Scanner sc =new Scanner(System.in);
Reservation r=new Reservation();
try{
System.out.println("enter seat number");
int seat=sc.nextInt();
r.reserveseat(seat);
}
catch(Seatalreadybookedexception e)
{
System.out.println(e.getMessage());}
catch(IllegalArgumentException e)
{ System.out.println(e.getMessage());}
catch(java.util.InputMismatchException e)
{System.out.println("incorrect input! enter  number");}
finally
{System.out.println("transaction completed");}
sc.close();
}}