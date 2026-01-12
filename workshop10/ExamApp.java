package workshop10;


/**
 * Write a description of class ExamApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ExamApp
{
    public static void main(String[] args) {

        ScienceStudent s1 = new ScienceStudent(1, "Aarav", 48);
        System.out.println(s1);
        System.out.println(s1.calculateResult());

        ManagementStudent m1 =new ManagementStudent (2, "Neha", 42);
        System.out.println(m1);
        
        
       System.out.println(m1.calculateResult());
       
        
        
        
        
        
   
    }
}
