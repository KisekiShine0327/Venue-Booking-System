/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.db;

import ict.bean.TimeslotBean;
import ict.bean.VenueInfo;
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
public class TimeslotDb {
    public String url ="";
    public String username ="";
    public String password = "";
    
    public TimeslotDb(String url,String username,String password){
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
    
    public void CreateTimeslot(){
        Statement stmnt  = null;
        Connection cnnct = null;
        
        try{
            cnnct = getConnection();
            stmnt = cnnct.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS timeslot ("
                    + "timeId int(5) NOT NULL AUTO_INCREMENT,"
                    + "username varchar(25) NULL,"
                    + "bookingId varchar(10) NULL,"
                    + "venue_Id varchar(10) NOT NULL,"
                    + "venueName varchar(50) NULL,"
                    + "date varchar(50) NOT NULL,"
                    + "startTime int(5) NOT NULL,"
                    + "endTime int(5) NOT NULL,"
                    + "status varchar(10) NOT NULL,"
                    + "PRIMARY KEY (timeId)"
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

    
    public ArrayList<TimeslotBean> queryTLotByVID(String v_id){
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        TimeslotBean cb = null;
        ArrayList<TimeslotBean>timeBean = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM timeslot WHERE venue_Id=? AND NOT status=? AND NOT status=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, v_id);
            pStmnt.setString(2,"normal");
            pStmnt.setString(3,"delete");
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            timeBean = new ArrayList<TimeslotBean>();  
            
            while(rs.next()){
                cb = new TimeslotBean();
                
                cb.setTimeId(rs.getInt("timeId"));
                cb.setUsername(rs.getString("username"));
                cb.setBookingId(rs.getString("bookingId"));
                cb.setVenue_Id(rs.getString("venue_Id"));
                cb.setVenueName(rs.getString("venueName"));
                cb.setDate(rs.getString("date"));
                cb.setStartTime(rs.getInt("startTime"));
                cb.setEndTime(rs.getInt("endTime"));
                cb.setStatus(rs.getString("status"));
                
                timeBean.add(cb);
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
        return timeBean;
    }
    
    
    public boolean addRecord(String username, String bookingId, String venue_Id, String venueName,  String date, int startTime, int endTime, String status){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        boolean isSuccess = false;  
        String empty = null;
   
        try{
           cnnct = getConnection();
           String preQueryStatement = "INSERT INTO timeslot VALUES (?,?,?,?,?,?,?,?,?)";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           
           pStmnt.setString(1,empty);
           pStmnt.setString(2,username);
           pStmnt.setString(3,bookingId);
           pStmnt.setString(4,venue_Id);
           pStmnt.setString(5,venueName);
           pStmnt.setString(6,date);
           pStmnt.setInt(7,startTime);
           pStmnt.setInt(8,endTime);
           pStmnt.setString(9,status);
           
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
    
    public ArrayList<TimeslotBean> queryTLotByBID(String b_id){
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        TimeslotBean cb = null;
        ArrayList<TimeslotBean>timeBean = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM timeslot WHERE bookingId=? AND NOT status=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, b_id);
            pStmnt.setString(2,"normal");
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            timeBean = new ArrayList<>();  
            
            while(rs.next()){
                cb = new TimeslotBean();
                
                cb.setTimeId(rs.getInt("timeId"));
                cb.setUsername(rs.getString("username"));
                cb.setBookingId(rs.getString("bookingId"));
                cb.setVenue_Id(rs.getString("venue_Id"));
                cb.setVenueName(rs.getString("venueName"));
                cb.setDate(rs.getString("date"));
                cb.setStartTime(rs.getInt("startTime"));
                cb.setEndTime(rs.getInt("endTime"));
                cb.setStatus(rs.getString("status"));
                
                timeBean.add(cb);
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
        return timeBean;
    }
    
    
 public boolean ComfirmRecord(String id){
        boolean isDisable = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
            cnnct = getConnection();  
            String preQueryStatement = "UPDATE VenueBooking SET isStatus=? WHERE bookingID=?";
           
            pStmnt = cnnct.prepareStatement(preQueryStatement);

            pStmnt.setString(1,"disable");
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
 
    public ArrayList<TimeslotBean> queryTLotByVIDForStaff(String v_id){
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        TimeslotBean cb = null;
        ArrayList<TimeslotBean>timeBean = null;
        String empty = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM timeslot WHERE venue_Id=? AND NOT status=? AND NOT status=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, v_id);
            pStmnt.setString(2,"booking");
            pStmnt.setString(3,"delete");
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            timeBean = new ArrayList<>();  
            
            while(rs.next()){
                cb = new TimeslotBean();
                
                cb.setTimeId(rs.getInt("timeId"));
                cb.setUsername(rs.getString("username"));
                cb.setBookingId(rs.getString("bookingId"));
                cb.setVenue_Id(rs.getString("venue_Id"));
                cb.setVenueName(rs.getString("venueName"));
                cb.setDate(rs.getString("date"));
                cb.setStartTime(rs.getInt("startTime"));
                cb.setEndTime(rs.getInt("endTime"));
                cb.setStatus(rs.getString("status"));
                
                timeBean.add(cb);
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
        return timeBean;
    }
     
    public boolean deleteRecord(String id){
        boolean isDelete = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE timeslot SET status=? WHERE timeId=?";
           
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
    
    public boolean disableRecord(String id){
        boolean isDisable = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE timeslot SET status=? WHERE timeId=?";
           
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
           String preQueryStatement = "UPDATE timeslot SET status=? WHERE timeId=?";
           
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
    
    public boolean deleteRecordByBookingId(String id){
        boolean isDelete = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE timeslot SET status=? WHERE bookingId=?";
           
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
    
    
}
