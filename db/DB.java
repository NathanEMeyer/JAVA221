/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class DB 
{

    public static void main(String[] args)
    {
        try(Connection conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/db", "root", "nathan3110"))
        {
            Statement stat =conn.createStatement();
            stat.execute("CREATE TABLE Test(Name VARCHAR(20), Age integer)");
            stat.execute("INSERT INTO Test VALUES('Romeo',20),('John',21)");
            //ResultSet result = stat.executeQuery("select * from Test");
            
            
            Scanner keyboard = new Scanner(System.in);
            /*
            String info = "'"+keyboard.nextLine()+"'";
            info += (","+keyboard.nextLine());
            stat.execute("INSERT INTO Test VALUES("+info+")");
            */
            // this is the same as above and is prefered by teacher but above is way funnier
            PreparedStatement pstat = conn.prepareStatement("insert into Test values(?,?)");
            String s = keyboard.nextLine();
            int i = keyboard.nextInt();
            pstat.setString(1, s);
            pstat.setInt(2,i);
            pstat.executeUpdate();
            
            s = "John";
            
            pstat = conn.prepareStatement("select * from Test where name =?");
            pstat.setString(1, s);
            ResultSet result = pstat.executeQuery();
            while(result.next())
            {
                System.out.println(result.getString(1)+" "+result.getInt(2));
                
            }
            System.out.println();
            
           result = stat.executeQuery("select * from Test");
           
           ResultSetMetaData Meta = result.getMetaData();
           
           System.out.println(Meta.getColumnCount());
           
           for(int j=1; j<=Meta.getColumnCount(); j++)
           {
               System.out.println(Meta.getColumnName(j));
           }
           
           
           while(result.next())
            {
                System.out.println(result.getString(1)+" "+result.getInt(2));
                
            }
            stat.execute("drop table Test");
            conn.close();
            stat.close();
            pstat.close();
            result.close();
        }
        catch(SQLException ex)
        {
            System.out.println(ex);
        }
            
        
        
    }
    
}
