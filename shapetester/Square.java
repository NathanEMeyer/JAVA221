/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shapetester;

/**
 *
 * @author 17248
 */
public class Square extends Shape
{
    double side;
    
    Square(double side)
    {
        super("Square");
        this.side = side;
    }
    
    public double area() 
    {
        return side * side;
    }
    
    public void display()
    {
        System.out.println("The shape is "+shapeName+" and it's area is "+this.area()+ " and cercumferiunce "+this.perimeter());
    }
    
    public double perimeter()
    {
        return side*4;
    }
}
