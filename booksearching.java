class Book{
int bookid;
String title;
String author;
double price;
 static int totalbooks=0;
Book(int bookid,String title,String author,double price)
{
this.bookid =bookid;
this.title=title;
this.author=author;
this.price=price;
totalbooks++;
}
void display()
{
System.out.println("bookid :"+bookid);
System.out.println("title :"+title);
System.out.println("author :"+author);
System.out.println("price"+price);

System.out.println();
}
void search(int id)
{
if(this.bookid==id)
System.out.println("bookid found");
else 
System.out.println("bookid not found");
}
void search(String t)
{
if(this.title.equalsIgnoreCase(t))
System.out.println("book title found");
else
System.out.println("book title not found");
}
Book costlierbook(Book b)
{
if(this.price>b.price)
return this;
else 
return b;
}}
 class Books{
public static void main(String[] args)
{
Book b1=new Book(101,"javapro","james",700);
Book b2=new Book(102,"pythonpro","john",900);
Book b3=new Book(103,"cpro","timothy",400);
System.out.println("book details:");
b1.display();
b2.display();
b3.display();
System.out.println("search operations");
b1.search(101);
b2.search("cpro");
Book costlier=b1.costlierbook(b2);
System.out.println("costlier book details:");
costlier.display();
System.out.println("total books count:"+Book.totalbooks);
} }  