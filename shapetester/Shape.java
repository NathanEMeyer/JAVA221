/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shapetester;

/**
 *
 * @author 17248
 */
public abstract class Shape 
{
    String shapeName;
    
    Shape(String shapeName)
    {
        this.shapeName = shapeName;
    }
    
    public abstract double area();
    public abstract double perimeter();
    
    public void display()
    {
        System.out.println("The shape is "+shapeName+" and it's area is "+this.area());
    }
    
    
}
