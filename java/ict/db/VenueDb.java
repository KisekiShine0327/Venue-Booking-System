/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.db;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ict.bean.*;

/**
 *
 * @author s1919
 */
public class VenueDb {
    public String url ="";
    public String username ="";
    public String password = "";
    
    public VenueDb(String url,String username,String password){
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
    
    public int getDbSize(){
        int dbSize = 1;
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM venueinfo";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                dbSize++;
            }
  
            pStmnt.close();
            cnnct.close();
  
        } catch(SQLException ex){
            while (ex != null){
                ex.printStackTrace();
                ex = ex.getNextException();
            }
        } catch (IOException ex){
            ex.printStackTrace();
        }
        
        return dbSize;        
    }
    
    
    public void CreateVenueInfo(){
        Statement stmnt  = null;
        Connection cnnct = null;
        
        try{
            cnnct = getConnection();
            stmnt = cnnct.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS venueInfo ("
                    + "venue_id varchar(10) NOT NULL,"
                    + "vName varchar(50) NOT NULL,"
                    + "vType varchar(10) NOT NULL,"
                    + "vCharge varchar(25) NOT NULL,"
                    + "vDescription varchar(60) NOT NULL,"
                    + "vLocation varchar(50) NOT NULL,"
                    + "vCapacity int(10) NOT NULL,"
                    + "vBookFee int(10) NOT NULL,"
                    + "vNextYearFee int(10) NOT NULL,"
                    + "vImage varchar(1000) NOT NULL,"
                    + "status varchar(30) NOT NULL,"
                    + "PRIMARY KEY (venue_id)"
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

    public boolean addRecord(String venue_id, String venueName, String vType, String vCharge, String venueDescription,  String venueLocation, int venueCapacity, int venuePrice, int nextYearPrice,  String venueImage){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        boolean isSuccess = false;
   
        try{
           cnnct = getConnection();
           String preQueryStatement = "INSERT INTO venueInfo VALUES (?,?,?,?,?,?,?,?,?,?,?)";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           
           pStmnt.setString(1,venue_id);
           pStmnt.setString(2,venueName);
           pStmnt.setString(3,vType);
           pStmnt.setString(4,vCharge);
           
           pStmnt.setString(5,venueDescription);
           pStmnt.setString(6,venueLocation);
           pStmnt.setInt(7,venueCapacity);
           pStmnt.setInt(8,venuePrice);
           pStmnt.setInt(9,nextYearPrice);
           pStmnt.setString(10,venueImage);
           pStmnt.setString(11,"normal");
           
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
    
    public ArrayList<VenueInfo> queryVenue(){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        ArrayList<VenueInfo>venues = null;
        VenueInfo cb = null;
        
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM venueinfo WHERE status=? ";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, "normal");
            
            venues = new ArrayList<VenueInfo>();
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            while(rs.next()){
                cb = new VenueInfo();
                
                cb.setVenue_id(rs.getString("venue_id"));
                cb.setVenueName(rs.getString("vName"));
                cb.setVType(rs.getString("vType"));
                cb.setVCharge(rs.getString("vCharge"));
                cb.setVenueDescription(rs.getString("vDescription"));
                cb.setVenueLocation(rs.getString("vLocation"));
                cb.setVenueCapacity(rs.getInt("vCapacity"));
                cb.setVenuePrice(rs.getInt("vBookFee"));
                cb.setNextYearPrice(rs.getInt("vNextYearFee"));
                cb.setVenueImage(rs.getString("vImage"));
                cb.setStatus(rs.getString("status"));
                
                venues.add(cb);      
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
        return venues;
    }
    

    
    public VenueInfo queryCustByID(String id){
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        VenueInfo cb = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM venueinfo WHERE venue_id=? AND status=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, id);
            pStmnt.setString(2,"normal");
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
              
            if(rs.next()){
                cb = new VenueInfo();
                
                cb.setVenue_id(rs.getString("venue_id"));
                cb.setVenueName(rs.getString("vName"));
                cb.setVType(rs.getString("vType"));
                cb.setVCharge(rs.getString("vCharge"));
                cb.setVenueDescription(rs.getString("vDescription"));
                cb.setVenueLocation(rs.getString("vLocation"));
                cb.setVenueCapacity(rs.getInt("vCapacity"));
                cb.setVenuePrice(rs.getInt("vBookFee"));
                cb.setNextYearPrice(rs.getInt("vNextYearFee"));
                cb.setVenueImage(rs.getString("vImage"));
                cb.setStatus(rs.getString("status"));
                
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
        return cb;
    }
    
    public boolean disableRecord(String id){
        boolean isDisable = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE venueinfo SET status=? WHERE venue_id=?";
           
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
           String preQueryStatement = "UPDATE venueinfo SET status=? WHERE venue_id=?";
           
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
           String preQueryStatement = "UPDATE venueinfo SET status=? WHERE venue_id=?";
           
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
    
    public boolean editRecord(VenueInfo cb){
        boolean isEdit = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();
           
           String nVenue_id = cb.getVenue_id();
           String nVName = cb.getVenueName();
           String nVType = cb.getVType();
           String nVCharge = cb.getVCharge();
           String nVDescription = cb.getVenueDescription();
           String nVLocation = cb.getVenueLocation();
           int nVenueCapacity = cb.getVenueCapacity();
           int nVBookFee = cb.getVenuePrice();
           int vNextYearFee = cb.getNextYearPrice();
           String nVenueImage = cb.getVenueImage();
           
           String preQueryStatement = "UPDATE venueinfo SET "
                   + "vName=?, vType=?, vCharge=?, vDescription=?, vLocation=?, vCapacity=?, vBookFee=?, vNextYearFee=?, vImage=?"
                   + "WHERE venue_id = ?";
           
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,nVName);
           pStmnt.setString(2,nVType);
           pStmnt.setString(3,nVCharge);
           pStmnt.setString(4,nVDescription);
           pStmnt.setString(5,nVLocation);
           pStmnt.setInt(6,nVenueCapacity);
           pStmnt.setInt(7,nVBookFee);
           pStmnt.setInt(8,vNextYearFee);
           pStmnt.setString(9,nVenueImage);
           pStmnt.setString(10,nVenue_id);
   
           int rowCount = pStmnt.executeUpdate();
           
           if(rowCount >= 1){
               isEdit = true; 
               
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
        return isEdit;
    }
    
    public ArrayList<VenueInfo> queryVenueForStaff(){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        ArrayList<VenueInfo>venues = null;
        VenueInfo cb = null;
        
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM venueinfo WHERE NOT status=? ";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, "delete");
            
            venues = new ArrayList<VenueInfo>();
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            
            while(rs.next()){
                cb = new VenueInfo();
                
                cb.setVenue_id(rs.getString("venue_id"));
                cb.setVenueName(rs.getString("vName"));
                cb.setVType(rs.getString("vType"));
                cb.setVCharge(rs.getString("vCharge"));
                cb.setVenueDescription(rs.getString("vDescription"));
                cb.setVenueLocation(rs.getString("vLocation"));
                cb.setVenueCapacity(rs.getInt("vCapacity"));
                cb.setVenuePrice(rs.getInt("vBookFee"));
                cb.setNextYearPrice(rs.getInt("vNextYearFee"));
                cb.setVenueImage(rs.getString("vImage"));
                cb.setStatus(rs.getString("status"));
                
                venues.add(cb);      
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
        return venues;
    }

    public VenueInfo queryCustByIDForStaff(String id){
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        VenueInfo cb = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM venueinfo WHERE venue_id=? AND NOT status=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, id);
            pStmnt.setString(2,"delete");
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
              
            if(rs.next()){
                cb = new VenueInfo();
                
                cb.setVenue_id(rs.getString("venue_id"));
                cb.setVenueName(rs.getString("vName"));
                cb.setVType(rs.getString("vType"));
                cb.setVCharge(rs.getString("vCharge"));
                cb.setVenueDescription(rs.getString("vDescription"));
                cb.setVenueLocation(rs.getString("vLocation"));
                cb.setVenueCapacity(rs.getInt("vCapacity"));
                cb.setVenuePrice(rs.getInt("vBookFee"));
                cb.setNextYearPrice(rs.getInt("vNextYearFee"));
                cb.setVenueImage(rs.getString("vImage"));
                cb.setStatus(rs.getString("status"));   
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
        return cb;
    }
    
    
    
}
