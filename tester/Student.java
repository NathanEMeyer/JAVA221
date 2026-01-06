/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tester;


public class Student 
{
    private static int totalStudents;
    
    private String name;
    private int age;
    protected double gpa;
    private String studentId;
    
    
    
    public Student()
    {
        this.name = null;
        this.age =0;
        this.gpa =0;
        this.studentId = null;
        Student.totalStudents++;
    }
    public Student(Student s)
    {
        this.name =s.getName();
        this.age =s.getAge();
        this.gpa =s.getGpa();
        this.studentId=s.getId();
        Student.totalStudents++;
    }
    public Student(String vname)
    {
        this.name = vname;
        this.age =0;
        this.gpa =0;
        this.studentId = "unknown";
        Student.totalStudents++;
    }
    public Student(String vname, int vage, double vgpa, String vId)
    {
        this.name = vname;
        this.age = vage;
        this.gpa = vgpa;
        this.studentId = vId;
        Student.totalStudents++;
    }
    
    public void setName(String vname)
    {
        this.name = vname;
    }
    
    public void setAge(int vage)
    {
        if(vage>0)
        this.age = vage;
        else
            System.out.println("No negitive");
    }
    
    public void setGpa(double vgpa)
    {
        this.gpa = vgpa;
    }
    
    public void setID(String vId)
    {
        this.studentId = vId;
    }
    
    
    
    
    public void updateInfo(String vname)
    {
        this.name = vname;
    }
    public void updateInfo(String vname,int vage)
    {
        this.name = vname;
        
        if(vage>0)
        this.age = vage;
        else
            System.out.println("No negitive");
    }
    public void updateInfo(String vname,int vage,double vgpa)
    {
        this.name = vname;
        
        if(vage>0)
        this.age = vage;
        else
            System.out.println("No negitive");
        
        this.gpa = vgpa;
        
    }
    public void updateInfo(String vname,int vage,double vgpa,String vId)
    {
        this.name = vname;
        
        if(vage>0)
        this.age = vage;
        else
            System.out.println("No negitive");
        
        this.gpa = vgpa;
        
        this.studentId = vId;
    }
    
    
    
    
    public String getName()
    {
        return this.name;
    }
    
    public int getAge()
    {
        return this.age;
    }
    
    public double getGpa()
    {
        return this.gpa;
    }
    
    public String getId()
    {
        return this.studentId;
    }
    
    public static int getTotalStudents()
    {
        
        return Student.totalStudents;
    }
    
    public boolean compare(Student s)
    {
        if(s.name.equals(this.name)&& s.studentId.equals(this.studentId)&&s.age == this.age)
            return true;
        else
            return false;
        
    }
    
    
    public void displayInfo()
    {
        System.out.print("name: "+this.name);
        System.out.print(" age: "+this.age);
        System.out.print(" gpa: "+this.gpa);
        System.out.println(" studentId: "+this.studentId);
    }
}
