/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape2;

import static java.lang.Math.PI;


/**
 *
 * @author 17248
 */
public class Circle implements Shape
{
    private String name;
    private double radius;
    
    Circle(double radius)
    {
        name ="Circle";
        this.radius = radius;
    }
    
    public double area() 
    {
        return Math.PI * radius * radius;
    }
    
    public void display()
    {
        System.out.println("The shape is "+this.name+" and it's area is "+this.area()+ " and cercumferiunce "+this.perimeter());
    }
    
    public double perimeter()
    {
        return Math.PI*2*this.radius;
    }
}
