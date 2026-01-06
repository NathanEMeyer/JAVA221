/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeetester;

/**
 *
 * @author 17248
 */
public class Intern extends Employee 
{
    private int durationMonths;
    public Intern(double sal, String dept, String Nm,int duration)
    {
        super(sal,dept,Nm);
        this.durationMonths = duration;
    }
   public void displayInfo()
   {
       super.displayInfo();
       System.out.print("and has will be working here for " + this.durationMonths + " months\n");
   }
}
