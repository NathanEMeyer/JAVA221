/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shape2;

/**
 *
 * @author 17248
 */
public class Shape2 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Shape s1 = null;
        Shape c1 = new Circle(7);

        c1.display();
        
        s1 = new Rectangle(4,4);
        
        s1.display();
    }
    
}
