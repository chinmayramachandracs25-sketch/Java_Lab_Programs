import java.util.Scanner;
class student
{
   int usn;
   String name;
void accept()
{
   Scanner scanner=new Scanner(System.in);
   System.out.println("Eneter NAME:");
   name=scanner.nextLine();
   System.out.println("Eneter USN:");
   usn=scanner.nextInt();
   
}
void display()
{
   System.out.println("USN:"+usn);
   System.out.println("NAME:"+name);
}
public static void main(String args[])
{
   student s1=new student();
   student s2=new student();
   student s3=new student();
   s1.accept();
   s1.display();
   s2.accept();
   s2.display();
   s3.accept();
   s3.display();
}
}