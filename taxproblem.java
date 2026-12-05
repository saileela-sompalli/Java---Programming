import java.util.Scanner;
public class taxproblem {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        float pencil=sc.nextFloat();
        float pen=sc.nextFloat();
        float eraser=sc.nextFloat();
        float total=pencil+pen+eraser;
        float tax=total*0.18f;
        float bill=total+tax;
        System.out.print("Total amount of tax :"+bill);
        sc.close();
    }
}
