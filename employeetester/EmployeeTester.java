/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package employeetester;

/**
 *
 * @author 17248
 */
public class EmployeeTester 
{

    public static void main(String[] args)
    {

        Employee e1 = new Employee(1500.90, "Manufacturing", "John Smith" );
        e1.displayInfo();
        
        Manager m1 = new Manager(2000.50, "Manufacturing", "Scott Drew", 10);
        m1.displayInfo();
        m1.approveLeave("Richard");
        
        Intern i1 = new Intern(1500.00,"Manufacturing","James", 4);
        i1.displayInfo();

        Employee e2 = new Intern(1500.00,"Manufacturing","Mathew", 4);
        e2.displayInfo();
    }
}
