/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dataanalyzer;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 *
 * @author 17248
 */
public class DataAnalyzer 
{

    public static void main(String[] args)
    {
        //import java.io.PrintWriter;
        //import java.io.FileNotFoundException;
        Scanner keyboard = new Scanner(System.in);
        System.out.println("What is the files name?");
        String fileName= keyboard.next();
        
        try 
        {
            double[] data = readFile(fileName);
            
            double sum = 0;
            
            for(double d:data)
            {
                sum = sum+d;
            }
            System.out.println("The sum");
            
        }
        
        catch (FileNotFoundException ex) 
        {
            ex.printStackTrace();
            System.out.println("File doesn't exsist");
        }
        
        catch (NoSuchElementException ex)
        {
            ex.printStackTrace();
            System.out.println("File has bad content");
        }
        
        catch (IOException ex)
        {
            ex.printStackTrace();
        }

        keyboard.close();
        

    }
    
    public static double[] readFile(String filename) throws IOException
    {
        
        
        try(Scanner in = new Scanner(new File(filename)))
        {
            return readData(in);
        }
        
    }
    public static double[] readData(Scanner in) throws IOException
    {
        double[] data = new double[in.nextInt()];
        
        for(int i=0; i< data.length; i++)
        {
            data[i]=in.nextInt();
        }
        
        if(in.hasNext())
        {
            throw new IOException("end of file expected");
        }
        
        return data;
    }
}
