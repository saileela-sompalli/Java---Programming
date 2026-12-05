import java.util.Scanner;
public class squarearea {
    public static void main(String args[])
    {
        //This program is used to find area of square
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter side of square:");
        int side=sc.nextInt();
        int area=side*side;
        System.out.println("Area of square:"+area);
        sc.close();
    }
}
