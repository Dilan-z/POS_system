package pos.nsbm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 */
public class ConnectXampMysql {
 
    
    public static Connection conn() throws SQLException{

      try{  
        Class.forName( "com.mysql.cj.jdbc.Driver");
        String url ="jdbc:mysql://localhost:3307/pos?zeroDateTimeBehavior=CONVERT_TO_NULL";
      String username="root";
      String password ="";
Connection conn = DriverManager.getConnection(url, username, password);
return conn;
              
              }catch(ClassNotFoundException e)  {
               JOptionPane.showMessageDialog(null, e);
                }     
             
     return null;   
    }
}
