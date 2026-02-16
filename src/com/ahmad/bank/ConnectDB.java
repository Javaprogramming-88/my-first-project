 
package com.ahmad.bank;

import java.sql.*;
import javax.swing.JOptionPane;
public class ConnectDB {
        
    public static Connection connectsqlDB(){
        Connection con = null;
       
        try{

            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankswing","root","");           
            //System.out.println("sucessfully");                 
        }catch(Exception e){
        JOptionPane.showMessageDialog(null, e);
        }
     
    return con;
    }
}
