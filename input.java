import java.util.Scanner;
public class input {
    public static void main(String args[])
    {
        //This program is to find sum of two numbers using user input
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number:");
        int a=sc.nextInt();
        System.out.print("Enter second number:");
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println("Sum of two number is:"+sum); 
        sc.close();       
    }
}
