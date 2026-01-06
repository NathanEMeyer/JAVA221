/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package addresstest;

/**
 *
 * @author 17248
 */
public class Address 
{
    private int houseNumber;
    private String streetName;
    private int appartmentNumber;
    private String city;
    private String state;
    private int zipCode;
    
    public Address(int houseNumber, String streetName, int appartmentNumber, String city, String state, int zipCode)
    {
        this.houseNumber = houseNumber;
        this.streetName =streetName;
        this.appartmentNumber = appartmentNumber;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
    }
    
    public Address(int houseNumber, String streetName, String city, String state, int zipCode)
    {
        this.houseNumber = houseNumber;
        this.streetName =streetName;
        this.appartmentNumber = 0;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
    }
    
    public void print()
    {
        if(this.appartmentNumber ==0)
        {
            System.out.println(this.houseNumber+" "+this.streetName+"\n"+this.city+" "+this.state+" "+ this.zipCode);
        }
        else
        {
            System.out.println(this.houseNumber+" apt:"+this.appartmentNumber+" "+this.streetName+
                    "\n"+this.city+" "+this.state+" "+ this.zipCode);
        }
    }
    
    public boolean comesBefore(Address other)
    {

        if(this.houseNumber>other.houseNumber)
        {
            return true;
        }
        else
        {
            return false;
        }

    }
    
    public int getZip()
    {
        return this.zipCode;
    }
}
