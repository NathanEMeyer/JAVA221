/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeetester;

/**
 *
 * @author 17248
 */
public class Employee 
{
    private double salary;
    protected String department;
    public String name;
    public Employee(double sal, String dept, String Nm)
    {
    this.salary = sal;
    this.department = dept;
    this.name = Nm;
    }
    
    public void displayInfo()
    {
    System.out.print ("The employee "+ name + " works in the department "+
    this.department+ " has a salary ");
    System.out.printf("$%-10.2f",this.salary);
    System.out.print("\n");
    }
    
    public void setSalary(double newSalary)
    {
        if(newSalary > this.salary)
        {
            this.salary = newSalary;
        }
        else
        {
            System.out.println("The new salary is smaller then the origanal and will not be changed");
        }
    }
}
