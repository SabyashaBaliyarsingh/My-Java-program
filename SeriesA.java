class SeriesA{
public static void main(String args[]){
int n=Integer.parseInt(args[0]);
double sum=0.0;
for(int i=1;i<=n;i++){
System.out.println("1/"+i);
if(i<n) 
System.out.print(" + ");
sum=sum+(1.0/i);
}
System.out.println("\nSum= "+ sum);
}
}

