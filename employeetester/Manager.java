/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeetester;

public class Manager extends Employee
{
    public int teamSize;
    public Manager(double sal, String dept, String N, int Tsize)
    {
    super( sal, dept, N);
    teamSize = Tsize;
    }
    
    public void displayInfo()
    {
    super.displayInfo();
    System.out.print("The number of people reporting to him is "+ teamSize + "\n");
    }
    
    public void approveLeave(String Empname)
    {
        System.out.println("The manager "+ this.name +" has approved the leave for the employee "+ Empname);
    }
}

