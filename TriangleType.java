import java.util.Scanner;

class TriangleType{
public static void main(String[]args){
Scanner sc= new Scanner(System.in);

System.out.print("enter three sides");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();

if(a+b>c && a+c>b && b+c>a){
if(a==b && b==c )
System.out.println("eqilateral triangle");

else if(a==b && b==c && a==c)
System.out.println("isoceles triangle");

else 
System.out.println("scalene triangle");
}
else{
System.out.println("not a triangle");
}
}
}







 
 