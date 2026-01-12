package workshop10;


/**
 * Write a description of class OrderApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderApp
{
   public static void main(String[] args)
   {
       NormalOrder o1= new NormalOrder(200,"Amy",800);
       PremiumOrder p1= new PremiumOrder(201,"Harry",850);
       
       System.out.println(o1);
       System.out.println(o1.calculateFinalAmount(150));
       
       
       System.out.println(p1);
       System.out.println(p1.calculateFinalAmount(100));
       
   }
}