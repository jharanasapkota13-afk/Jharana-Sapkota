import java.util.Scanner;

/**
 * Write a description of class WaterMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterMonitor
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the water level in litre");
        double waterlevel=sc.nextDouble();
        System.out.println("The water level is:"+waterlevel+"Litres");
        if(waterlevel>=1200)
        {
            System.out.println("The water level is 1200l or more");
            
        }
        else
        System.out.println("The water level is normal");
        
        
        
        

        
    }
    
}
    
    
    
    
