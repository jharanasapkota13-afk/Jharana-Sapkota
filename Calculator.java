import java.util.Scanner;

/**
 * Write a description of class Calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Calculator
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number");
        float firstnumber=sc.nextFloat();
        
        System.out.println("Enter the second number");
        float secondnumber=sc.nextFloat();
        
        float sum=firstnumber+secondnumber;
        float diff=firstnumber-secondnumber;
        float multiply=firstnumber*secondnumber;
        float div=firstnumber/secondnumber;
        
        System.out.println("The sum is:"+sum);
        System.out.println("The diff is:"+diff);
        System.out.println("The multiply is:"+multiply);
        System.out.println("The div is:"+div);
        

    }
}