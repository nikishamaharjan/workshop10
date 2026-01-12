package workshop10;


/**
 * Write a description of class DeliveryApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DeliveryApp
{
   public static void main(String [] args)
   {
       BikeDelivery b1= new BikeDelivery(122,"Nikisha",9000.0);
       System.out.println(b1);
        System.out.println(b1.calculatePayment());
       
       CarDelivery c1=new CarDelivery(233,"Any",6000.0);
       System.out.println(c1);
       
       
       System.out.println(c1.calculatePayment());
      
       
      
       
   }
}