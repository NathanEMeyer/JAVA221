/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exceptionhandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author 17248
 */
public class ExceptionHandling 
{

    public static void main(String[] args) 
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("What is the files name?");
        String fileName= keyboard.next();

        try
        {
            String[] data = readFile(fileName);
            
            for(int i=0; i<data.length; i++)
            {
                System.out.println(data[i]);
            }
            
        }
        catch (FileNotFoundException ex) 
        {
            ex.printStackTrace();
            System.out.println("File doesn't exsist");
        }
        
        catch (NumberFormatException ex)
        {
            ex.printStackTrace();
            System.out.println("File has bad content");
        }
        
        catch (IOException ex)
        {
            ex.printStackTrace();
        }
        finally
        {
            keyboard.close();
        }
        
        keyboard.close();

    }
    
    public static String[] readFile(String filename) throws IOException
    {
        
        
        try(Scanner in = new Scanner(new File(filename)))
        {
            return readData(in);
        }
        
    }
    
    public static String[] readData(Scanner in)
    {
        String[] data = new String[3];
        
        for(int i =0; i<3; i++)
        {
                
            data[i] = in.next();

            int checker=0;
            //checking if there is a number where their should be for the data we are given.
            for(int j=0; j<data[i].length();j++)
            {
                
                if(data[i].charAt(j) =='1'||data[i].charAt(j) =='2'||data[i].charAt(j) =='3'
                        ||data[i].charAt(j) =='4'||data[i].charAt(j) =='5'||data[i].charAt(j) =='6'
                        ||data[i].charAt(j) =='7'||data[i].charAt(j) =='8'||data[i].charAt(j) =='9'
                        ||data[i].charAt(j) =='0')
                {
                    data[i] = data[i].replace(",", " - ");
                    
               
                    j=data[i].length();
                }
                checker =j+1;
            }
            if(checker == data[i].length())
            {
                throw new NumberFormatException("No number found in the entry");
            }
        }
        
        return data;
    }
    
    
}
