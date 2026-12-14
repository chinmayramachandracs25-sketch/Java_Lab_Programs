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
}D
public static void main(String args[])
{
student[] s=new student[3];
for (int i=0; i<3; i++)
{
   s[i]=new student();
   s[i].accept();
}
for (int i=0; i<3; i++)
{
   s[i].display();
}
}
}