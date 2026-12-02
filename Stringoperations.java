import java.util.Scanner;
class Stringoperations{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("enter student mail:");
String email=sc.nextLine();
System.out.println("length:"+email.length());
int pos=email.indexOf('@');
if (pos!=-1)
{
String user=email.substring(0,pos);
System.out.println("username:"+user);

String domain=email.substring(pos+1);
System.out.println("domain:"+domain);

if(domain.equals("bmsce.ac.in"))
System.out.println("belongs to institution");
else
System.out.println("does not belongs to institution");
}
else
System.out.println("invalid mail:");

String lemail=email.toLowerCase();
System.out.println("lowercase of eamil:"+lemail);

System.out.println("enter a prefix");
String prefix=sc.nextLine();
if(email.startsWith(prefix))
System.out.println("yes,mail starts with"+prefix);
else 
System.out.println("no,mail doesnot starts with"+prefix);
 
if(email.endsWith("bmsce.ac.in"))
System.out.println("valid domain");
else 
System.out.println("invalid domain");

String nemail=email.replace("bmsce.ac.in","cse.bmsce.ac.in");
System.out.println("updated mail:"+nemail);

System.out.println("enter a sequence");
String seq=sc.nextLine();
if(email.contains(seq))
System.out.println("contains"+seq);
else 
System.out.println("doesn't contains "+seq);

System.out.println("email:"+email.trim());

System.out.println("enter another mail");
String e=sc.nextLine();
if(email.equalsIgnoreCase(e))
System.out.println("identical");
else
System.out.println("not identical");
sc.close();
}}