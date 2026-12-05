import java.util.Scanner;
public class product {
  public static void main(String args[])
  {
    //This program is to find product of two numbers using user input
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    int product=a*b;
    System.out.print("Product of two number is:"+product);
    sc.close();
  }  
}
