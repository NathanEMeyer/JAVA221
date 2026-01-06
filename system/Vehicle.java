/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicle.management.system;

/**
 *
 * @author 17248
 */
public abstract class Vehicle 
{
    private String model;
    private String color;
    private double price;
    
    Vehicle(String model, String color, double price)
    {
        this.model = model;
        this.color = color;
        this.price = price;
    }
    
    public abstract double calculateTax();
    
    public double getprice()
    {
        return this.price;
    }
    public String getmodel()
    {
        return this.model;
    }
    public String getcolor()
    {
        return this.color;
    }
    
    public void display()
    {
        System.out.println("The model is "+ this.model+" and the color is "+this.color+" and the price before tax is "+this.price);
    }
}
