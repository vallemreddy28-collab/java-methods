import java.util.Scanner;
   class MethodAverage{
       static int average(int a,int b,int c){
           return(a+b+c)/3;
    }
   public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter 1 number");
  int x=sc.nextInt();
    System.out.print("Enter 2 number");
  int y= sc.nextInt();
    System.out.print("Enter 3 number");
   int z=sc.nextInt();
  int result=average(x,y,z);
 System.out.println("Average= " +result);
 }
}