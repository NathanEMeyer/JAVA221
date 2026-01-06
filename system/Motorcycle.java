/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicle.management.system;

/**
 *
 * @author 17248
 */
public class Motorcycle extends Vehicle implements Insurable 
{
    private int engineCapacity;
    Motorcycle(String model, String color, double price, int engineCapacity)
    {
        super(model,color,price);
        this.engineCapacity = engineCapacity;
    }
    
    public double calculateTax()
    {
        return 0.15*super.getprice();
    }
    
    public double calculateInsurance()
    {
        return(this.calculateTax()+super.getprice())*0.045;
    }
    
    public void displayInsuranceInfo()
    {
        System.out.println("The yearly insurace on your car is $"+this.calculateInsurance());
    }
    
    public void display()
    {
        System.out.println("The model is "+ super.getmodel()+" ,the color is "+super.getcolor()+" ,the price before tax is $"
                +super.getprice() + " ,the tax is $"+ this.calculateTax() +" ,and the price after tax is $"+(this.calculateTax()+super.getprice()));
        this.displayInsuranceInfo();
    }
}
