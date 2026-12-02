abstract class Energysource{
int eid;
String ename;
double egen;
Energysource(int eid,String ename,double egen)
{
this.eid=eid;
this.ename=ename;
this.egen=egen;
}
abstract double calceff();
void details()
{
System.out.println("source id:"+eid); 
System.out.println("source name:"+ename);
System.out.println("energy generated:"+egen);
System.out.println("energy efficiency :"+calceff());
}}
class Solarenergy extends Energysource
{
Solarenergy(int eid,String ename,double egen)
{
super( eid, ename, egen);
}

double calceff()
{
return ((egen/5000)*100);
}
}
class Windenergy extends Energysource
{
Windenergy(int eid,String ename,double egen)
{
super( eid, ename, egen);
}

double calceff()
{
return ((egen/8000)*100);
}}
 class Energydemo
{
public static void main(String[] args)
{
Energysource source;
source=new Solarenergy(101,"solarplant",500);
System.out.println("solarenergy details:");
source.details();
System.out.println();
source=new Windenergy(102,"wind farm",8000);
System.out.println("windenergy details:");
source.details();
}}



