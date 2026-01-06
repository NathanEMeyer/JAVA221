/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape2;

/**
 *
 * @author 17248
 */
public class Rectangle implements Shape
{
    private String name;
    private double length;
    private double height;
    
    Rectangle(double length, double height)
    {
        name ="Rectangle";
        this.length = length;
        this.height = height;
    }
    
    public double area() 
    {
        return this.height * this.length;
    }
    
    public void display()
    {
        System.out.println("The shape is "+name+" and it's area is "+this.area()+ " and cercumferiunce "+this.perimeter());
    }
    
    public double perimeter()
    {
        return this.height*2 + this.length*2;
    }
}
