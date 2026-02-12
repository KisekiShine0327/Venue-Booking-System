/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.db;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author user
 */
public class CheckTableDb {
    public String url ="";
    public String username ="";
    public String password = "";
    
    public CheckTableDb(String url,String username,String password){
        this.url = url;
        this.username = username;
        this.password = password;
    }
    public Connection getConnection() throws SQLException,IOException{
        
        try{
            Class.forName("com.mysql.jdbc.Driver");
        }catch(ClassNotFoundException ex){
            ex.printStackTrace();
        }
        
        return DriverManager.getConnection(url,username,password);
    }
    
    public void CreateCheckTable(){
        Statement stmnt  = null;
        Connection cnnct = null;
        
        try{
            cnnct = getConnection();
            stmnt = cnnct.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS checktable ("
                    + "checkId int(5) NOT NULL AUTO_INCREMENT,"
                    + "username varchar(25) NOT NULL,"
                    + "bookingId varchar(10) NOT NULL,"
                    + "venue_id varchar(10) NOT NULL,"
                    + "venueName varchar(50) NOT NULL,"
                    + "checkDate varchar(50) NOT NULL,"
                    + "checkInTime varchar(50)  NULL,"
                    + "checkOutTime varchar(50)  NULL,"
                    + "comment varchar(1000) NULL,"
                    + "staffName varchar(25) NULL,"
                    + "commentForStaff varchar(1000) NULL,"
                    + "isFinish varchar(1) NOT NULL,"
                    + "status varchar(10) NOT NULL,"
                    + "PRIMARY KEY (checkId)"
                    + ")";
            stmnt.execute(sql);
            stmnt.close();
            cnnct.close();
        }catch(SQLException ex){
            while(ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
    }
    
//    public boolean addRecord(int venueID, int bookingId, String guestName, String guestEmail){
//        Connection cnnct = null;
//        PreparedStatement pStmnt = null;
//        boolean isSuccess = false;
//        String empty = null;
//   
//        try{
//           cnnct = getConnection();
//           String preQueryStatement = "INSERT INTO venueguest VALUES (?,?,?,?,?)";
//           pStmnt = cnnct.prepareStatement(preQueryStatement);
//           pStmnt.setString(1,empty);
//           pStmnt.setInt(2,venueID);
//           pStmnt.setInt(3,bookingId);
//           pStmnt.setString(4,guestName);
//           pStmnt.setString(5,guestEmail);
//
//          
//           int rowCount = pStmnt.executeUpdate();
//           if(rowCount >= 1){
//               isSuccess = true; 
//           }
//           
//           pStmnt.close();
//           cnnct.close();
//        }catch(SQLException ex){
//            while(ex != null){
//                ex.printStackTrace();
//                ex = ex.getNextException();
//            }
//        }catch(IOException ex){
//            ex.printStackTrace();
//        }
//        return isSuccess;
//    }
}
