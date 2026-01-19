import java.util.Scanner;
class quadraticRoots {
       public static void main(String[] args)
{
     Scanner sc= new scanner(System.in);
	 System.out.print("enter a number:");
	 int n= sc.nextInt();
	 int original=n,rev=0;
	 
	 while(n>0) {
	 int d=n%10;
	 rev=rev*10+d;
	 n=n/10;
	 }
	 if(*rev==original)
	 System.out.println("palindrome");
	 else
	 System.out.println("not palindrome");
	 }
	 }
	 
	 