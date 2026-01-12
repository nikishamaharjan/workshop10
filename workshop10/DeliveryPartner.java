package workshop10;


/**
 * Write a description of class DeliveryPartner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DeliveryPartner
{
    private  int partnerId;
    private String name;
    private double basePay;
    
    
    public DeliveryPartner(int partnerId, String name, double basePay)
    {
        this. partnerId=  partnerId;
        this.name= name;
        this.basePay= basePay;
    }
    
    
    public int getPartnerId()
   {
       return this.partnerId;
   }
   
   public void setPartnerId(int partnerId)
   {
       this.partnerId=partnerId;
   }
   
   public String getName()
   {
       return this.name;
   }
   
   public void setName(String name)
   {
       this.name=name;
   }
   
   public double getBasePay()
   {
       return this.basePay;
   }
   
   public void setBasePay(double basePay)
   {
       this.basePay=basePay;
   }
   
   @Override
   public String toString()
   {
      return"PartnerId:" + this.partnerId +",Name:" + this.name+ ",BasePay:"+ this.basePay;
   }
   
    public double calculatePayment() {
        return basePay;
    }
    
    
}
