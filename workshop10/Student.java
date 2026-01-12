package workshop10;


/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
 
    private int rollNo;
    private String name;
    private int marks;

    public Student(int rollNo, String name, int marks)
    {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    
    public int getRollNo() {
        return this. rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return this.marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    
    public String calculateResult() {
        if(marks>=40)
        {
            return"Pass";
        }
        else
        {
            return "Fail";
        }
    }
    
     public String calculateResult(int graceMarks) {
        if(marks+graceMarks>40)
        {
            return"Pass";
        }
        else
        {
            return "Fail";
        }
    }

  
    @Override
    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks;
    }
    
    
}

