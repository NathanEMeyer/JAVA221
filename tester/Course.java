/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tester;

public class Course 
{
    
    private String courseName;
    private Student[] enrolledStudents;
    private int capacity;
    private int size;
    
    public Course(String courseName, int capacity)
    {
        this.courseName = courseName;
        this.capacity = capacity;
        this.size =0;
        this.enrolledStudents = new Student[this.capacity];
        
    }
    
    public Course(String courseName, Student[] stud)
    {
        this.courseName = courseName;
        this.capacity = stud.length;
        this.size =stud.length;
        this.enrolledStudents = new Student[this.capacity];
        
        for(int i=0; i<stud.length; i++)
        {
            this.enrolledStudents[i] = stud[i];
        }
        
        
    }
    
    public Course(Course C)
    {
        this.courseName = C.courseName;
        this.capacity = C.capacity;
        this.size =C.size;
        this.enrolledStudents = new Student[this.capacity];
        
        for(int i=0; i<C.enrolledStudents.length; i++)
        {
            this.enrolledStudents[i] = C.enrolledStudents[i];
        }
        
    }
    
    public void addStudent(Student s)
    {
        if(this.size == this.capacity )
        {
            System.out.println("The Class is full");
        }
        else
        {
            this.enrolledStudents[this.size] = s;
            System.out.println("The student "+s.getName()+" has been added to the course");
            this.size++;
            System.out.println("The size of the course is "+this.size);
        }
    }
    
    public void printTopper()
    {
        int highestGpa =0;
        for(int i=1; i<this.size; i++)
        {
            if(this.enrolledStudents[highestGpa].getGpa() < this.enrolledStudents[i].getGpa())
            {
                highestGpa =i;
            }
        }
        
        this.enrolledStudents[highestGpa].displayInfo();
        //System.out.println("The highest gpa in the class belongs to "+ enrolledStudents[highestGpa].getName()
                //+" with a gpa of "+enrolledStudents[highestGpa].getGpa());
    }
    
    public Student[] getEnrolledStudents()
    {
        return this.enrolledStudents;
    }
    
    
}
