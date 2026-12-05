import java.util.Scanner;
public class area {
    public static void main(String args[])
    {
        //This program is used to find area of circle
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter radius of circle:");
        float r=sc.nextFloat();
        double area=3.14*r*r;
        System.out.println("Area of circle is:"+area);
        sc.close();
    }
}
