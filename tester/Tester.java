/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tester;

/**
 *
 * @author 17248
 */
public class Tester 
{

    public static void main(String[] args) 
    {
        Student s1 = new Student("nathan",20,2.8,"1");
        Student s2 = new Student("nathanT",19,3.1,"2");
        Student s3 = new Student("mathew");
        
        
        
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        
        System.out.println("\nUpdating info for mathew");
        s3.updateInfo("mathew", 19, 3.0, "3");
        s3.displayInfo();
        
        System.out.println("\nPrinting total students: "+Student.getTotalStudents());
        
        Course javaC = new Course("Java",10);
        System.out.println("\nCreated new Course called Java\n");
        
        javaC.addStudent(s1);
        javaC.addStudent(s2);
        javaC.addStudent(s3);

        
        System.out.println("\nAdded all students from before ");
        
        System.out.println("\nThe info for the student with the highest GPA is: ");
        javaC.printTopper();
        
        System.out.println("\nShowing s5 =s1 which is shared refrence ");
        Student s5 = s1;
        s5.setName("not nathan");
        
        s5.displayInfo();
        s1.displayInfo();
        
        s1.setName("nathan");
        
        System.out.println("\nShowing s4 = new Student(s1) which is deep copy ");
        Student s4 = new Student(s1);
        
        s4.setName("not nathan");
        
        s1.displayInfo();
        
        s4.displayInfo();
        
        
        Course IST311 = new Course(javaC);
        Course c3 = new Course("Operating System",javaC.getEnrolledStudents());
        
        IST311.addStudent(s4);
        IST311.addStudent(s5);
        
    }
    
}
