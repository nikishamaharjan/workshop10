package workshop10;


/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
   private int Id;
   private String name;
   
   public Person(int Id, String name)
   {
       this.Id= Id;
       this.name= name;
   }
   
   public int getId()
   {
       return this.Id;
   }
   
   public void setId(int Id)
   {
       this.Id=Id;
   }
   
   public String getname()
   {
       return this.name;
   }
   
   public void setname()
   {
       this.name=name;
   }
   
   
   @Override
   public String toString()
   {
      return"Id:" + this.Id +",Name:" + this.name;
   }
   
   public double calculateSalary()
   {
       return 2000.0;
   }
   
   
   
   
   
   
}