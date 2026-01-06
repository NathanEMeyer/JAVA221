/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicletester;

/**
 *
 * @author 17248
 */
public class Vehicle 
{
    String model;
    String color;
    double price;
    
    public Vehicle()
    {
        model = null;
        color =null;
        price =0.0;
    }
    public Vehicle(String model, String color,double price)
    {
        this.model =model;
        this.color = color;
        this.price = price;
    }
    public Vehicle(Vehicle v1)
    {
        this.model = v1.model;
        this.color = v1.color;
        this.price = v1.price;
    }
    
    public void displayDetails()
    {
        System.out.println("the model is " + this.model +" the color is " + this.color+" and it is $"+this.price);
    }
    
    public void updateInfo(double newPrice)
    {
        this.price = newPrice;
    }
    
    public void updateInfo(double newPrice, String Color)
    {
        this.price = newPrice;
        this.color = Color;
    }
    
    public void updateInfo(double newPrice, String Color, String model)
    {
        this.price = newPrice;
        this.color = Color;
        this.model = model;
    }
    
    public double comparePrice(Vehicle other)
    {
        if(this.price < other.price)
        {
            return other.price-this.price;
        }
        else if(this.price > other.price)
        {
            return this.price - other.price;
        }
        else
        {
            return this.price;
        }
    }
    
    
}
