/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.db;

import ict.bean.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author user
 */
public class VenueGuestDb {
    public String url ="";
    public String username ="";
    public String password = "";
    
    public VenueGuestDb(String url,String username,String password){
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
    
    public void CreateVenueGuest(){
        Statement stmnt  = null;
        Connection cnnct = null;
        
        try{
            cnnct = getConnection();
            stmnt = cnnct.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS venueGuest ("
                    + "guestID int(5) NOT NULL AUTO_INCREMENT,"
                    + "venue_id varchar(10) NOT NULL,"
                    + "bookingId varchar(10) NOT NULL,"
                    + "guestName varchar(50) NOT NULL,"
                    + "guestEmail varchar(50) NOT NULL,"
                    + "status varchar(50) NOT NULL,"
                    + "isCheck varchar(50) NOT NULL,"
                    + "PRIMARY KEY (guestID)"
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
    
    public boolean addRecord(String venueID, String bookingId, String guestName, String guestEmail){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        boolean isSuccess = false;
        String empty = null;
   
        try{
           cnnct = getConnection();
           String preQueryStatement = "INSERT INTO venueguest VALUES (?,?,?,?,?,?,?)";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           
           pStmnt.setString(1,empty);
           pStmnt.setString(2,venueID);
           pStmnt.setString(3,bookingId);
           pStmnt.setString(4,guestName);
           pStmnt.setString(5,guestEmail);
           pStmnt.setString(6,"normal");
           pStmnt.setString(7,"no");

          
           int rowCount = pStmnt.executeUpdate();
           if(rowCount >= 1){
               isSuccess = true; 
           }
           
           pStmnt.close();
           cnnct.close();
        }catch(SQLException ex){
            while(ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
        return isSuccess;
    }
    
    public ArrayList<venueGuest> queryGuestByBID(String b_id){
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        venueGuest cb = null;
        ArrayList<venueGuest> guests = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM venueguest WHERE bookingId=? AND NOT status=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, b_id);
            pStmnt.setString(2,"delete");
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            guests = new ArrayList<>();  
            
            while(rs.next()){
                cb = new venueGuest();
                
                cb.setGuestID(rs.getInt("guestID"));
                cb.setVenueID(rs.getString("venue_id"));
                cb.setBookingId(rs.getString("bookingId"));
                cb.setGuestName(rs.getString("guestName"));
                cb.setGuestEmail(rs.getString("guestEmail"));
                cb.setStatus(rs.getString("status"));
                cb.setIsCheck(rs.getString("isCheck"));
                
                guests.add(cb);
            }
            
            pStmnt.close();
            cnnct.close();
        }catch(SQLException ex){
            while(ex !=null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
        return guests;
    }
    
    public boolean disableRecord(String id){
        boolean isDisable = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE venueguest SET status=? WHERE guestID=?";
           
           pStmnt = cnnct.prepareStatement(preQueryStatement);

            pStmnt.setString(1,"disable");
            pStmnt.setString(2,id);

//           pStmnt.setString(2,id);
   
           int rowCount = pStmnt.executeUpdate();
           
           if(rowCount >= 1){
               isDisable = true; 
           }
           
           pStmnt.close();
           cnnct.close();
        }catch(SQLException ex){
            while(ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
        return isDisable;
    }
            
    public boolean enableRecord(String id){
        boolean isDisable = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE venueguest SET status=? WHERE guestID=?";
           
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,"normal");
           pStmnt.setString(2,id);
   
           int rowCount = pStmnt.executeUpdate();
           
           if(rowCount >= 1){
               isDisable = true; 
           }
           
           pStmnt.close();
           cnnct.close();
        }catch(SQLException ex){
            while(ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
        return isDisable;
    }

    public boolean deleteRecord(String id){
        boolean isDelete = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE venueguest SET status=? WHERE guestID=?";
           
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,"delete");
           pStmnt.setString(2,id);
   
           int rowCount = pStmnt.executeUpdate();
           
           if(rowCount >= 1){
               isDelete = true; 
           }
           
           pStmnt.close();
           cnnct.close();
        }catch(SQLException ex){
            while(ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
        return isDelete;
    }

    public boolean editRecord(String id, String name, String email){
        boolean isDelete = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE venueguest SET guestName=?, guestEmail=? WHERE guestID=?";
           
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,name);
           pStmnt.setString(2,email);
           pStmnt.setString(3,id);
   
   
           int rowCount = pStmnt.executeUpdate();
           
           if(rowCount >= 1){
               isDelete = true; 
           }
           
           pStmnt.close();
           cnnct.close();
        }catch(SQLException ex){
            while(ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
        return isDelete;
    }

    public boolean checkForGuest(String id){
        boolean isDelete = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE venueguest SET status=? WHERE guestID=?";
           
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,"check");
           pStmnt.setString(2,id);
   
           int rowCount = pStmnt.executeUpdate();
           
           if(rowCount >= 1){
               isDelete = true; 
           }
           
           pStmnt.close();
           cnnct.close();
        }catch(SQLException ex){
            while(ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }
        return isDelete;
    }

    
}
