/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.db;

import ict.bean.VenueInfo;
import ict.bean.Venuebooking;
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
public class VenueBookingDb {
    public String url ="";
    public String username ="";
    public String password = "";
    
    public VenueBookingDb(String url, String username, String password){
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
    
    public void CreateVenueBooking(){
        Statement stmnt  = null;
        Connection cnnct = null;
        
        try{
            cnnct = getConnection();
            stmnt = cnnct.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS VenueBooking ("
                    + "bookingID varchar(10) NOT NULL,"         // AUTO_INCREMENT
                    + "username varchar(25) NULL,"
                    + "firstname varchar(50) NOT NULL,"
                    + "lastname varchar(50) NOT NULL,"                    
                    + "bookingPhone varchar(8) NOT NULL,"
                    + "bookingEmail varchar(50) NOT NULL,"
                    + "venue_id varchar(10) NOT NULL,"
                    + "bookingGuestNum int(5) NOT NULL,"
                    + "bookingFee int(5) NOT NULL,"
                    + "bookingPurpose varchar(50) NOT NULL,"
                    + "bookingDate varchar(50) NOT NULL,"
                    + "bookStartTime int(5) NOT NULL,"
                    + "bookEndTime int(5) NOT NULL,"
                    + "bookingVenueName varchar(50) NOT NULL,"
                    + "bookingStatus varchar(50) NOT NULL,"  
                    + "bookingCheckIn varchar(50) NULL,"
                    + "bookingCheckOut varchar(50) NULL,"
                    + "isStatus varchar(10) NULL,"
                    + "isCheck varchar(10) NULL,"
                    + "PRIMARY KEY (bookingID)"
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
    
    public int getDbSize(){ 
        int dbSize = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM VenueBooking";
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
    public int getTuenMun(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE venue_id='v10001'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    public int getShaTin(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE venue_id='v10006'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    public int getTsingYi(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE venue_id='v10003'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    public int getLeeWaiLee(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE venue_id='v10004'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    public int getChaiWan(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE venue_id='v10005'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
               count = rs.getInt(1);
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
        return count;        
    }
    
    public int getMarriage(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE bookingPurpose='Marriage'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    
    public int getParty(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE bookingPurpose='Party'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    
    public int getCompany(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE bookingPurpose='Company Activities '";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    
    public int getEvent(){ 
        int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE bookingPurpose='Event'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;        
    }
    
    public boolean addRecord(String booking_id, String username, String lName, String fName, String phone, String email,  String venue_id, int guestNo, int bookingFee, String purpose, String bookDate, int startTime, int endTime, String venue_Name, String requestStatus, String status, String isCheck){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        boolean isSuccess = false;
        
        String empty = null;
   
        try{
           cnnct = getConnection();
           String preQueryStatement = "INSERT INTO VenueBooking VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           
           pStmnt.setString(1,booking_id);
           pStmnt.setString(2,username);
           pStmnt.setString(3,lName);
           pStmnt.setString(4,fName);
           pStmnt.setString(5,phone);
           pStmnt.setString(6,email);
           pStmnt.setString(7,venue_id);
           pStmnt.setInt(8,guestNo);
           pStmnt.setInt(9,bookingFee);
           pStmnt.setString(10,purpose);
           pStmnt.setString(11,bookDate);
           pStmnt.setInt(12,startTime);
           pStmnt.setInt(13,endTime);
           pStmnt.setString(14, venue_Name);
           pStmnt.setString(15, requestStatus);
           pStmnt.setString(16,empty);
           pStmnt.setString(17,empty);
           pStmnt.setString(18,status);
           pStmnt.setString(19,isCheck);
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

    
    public ArrayList<Venuebooking> queryBookingForMember(String username){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        ArrayList<Venuebooking>booking = null;
        Venuebooking cb = null;
        
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM VenueBooking WHERE NOT isStatus=? AND NOT isStatus=? AND username=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, "delete");
            pStmnt.setString(2, "disable");
            pStmnt.setString(3, username);
            
            booking = new ArrayList<Venuebooking>();
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            
            while(rs.next()){
                cb = new Venuebooking();
                
                cb.setBookingID(rs.getString("bookingID"));
                cb.setUsername(rs.getString("username"));
                cb.setFName(rs.getString("firstname"));
                cb.setLName(rs.getString("lastname"));
                cb.setBookingPhone(rs.getString("bookingPhone"));
                cb.setBookingEmail(rs.getString("bookingEmail"));
                cb.setBookingVenueID(rs.getString("venue_id"));
                cb.setBookingGuestNum(rs.getInt("bookingGuestNum"));
                cb.setBookingCost(rs.getInt("bookingFee"));
                cb.setBookingPurpose(rs.getString("bookingPurpose"));
                cb.setBookingDate(rs.getString("bookingDate"));
                cb.setStartTime(rs.getInt("bookStartTime"));
                cb.setEndTime(rs.getInt("bookEndTime"));
                
                cb.setBookingVenueName(rs.getString("bookingVenueName"));
                cb.setBookingStatus(rs.getString("bookingStatus"));
                
                cb.setBookingCheckIn(rs.getString("bookingCheckIn"));
                cb.setBookingCheckOut(rs.getString("bookingCheckOut"));
                cb.setIsStatus(rs.getString("isStatus"));
                cb.setIsCheck(rs.getString("isCheck"));
                
                booking.add(cb);      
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
        return booking;
    }
    
    public ArrayList<Venuebooking> queryBookingForStaff(){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        ArrayList<Venuebooking>booking = null;
        Venuebooking cb = null;
        
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM VenueBooking WHERE NOT isStatus=? ";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, "delete");
            
            booking = new ArrayList<Venuebooking>();
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            
            while(rs.next()){
                cb = new Venuebooking();
                
                cb.setBookingID(rs.getString("bookingID"));
                cb.setUsername(rs.getString("username"));
                cb.setFName(rs.getString("firstname"));
                cb.setLName(rs.getString("lastname"));
                cb.setBookingPhone(rs.getString("bookingPhone"));
                cb.setBookingEmail(rs.getString("bookingEmail"));
                cb.setBookingVenueID(rs.getString("venue_id"));
                cb.setBookingGuestNum(rs.getInt("bookingGuestNum"));
                cb.setBookingCost(rs.getInt("bookingFee"));
                cb.setBookingPurpose(rs.getString("bookingPurpose"));
                cb.setBookingDate(rs.getString("bookingDate"));
                cb.setStartTime(rs.getInt("bookStartTime"));
                cb.setEndTime(rs.getInt("bookEndTime"));
                
                cb.setBookingVenueName(rs.getString("bookingVenueName"));
                cb.setBookingStatus(rs.getString("bookingStatus"));
                
                cb.setBookingCheckIn(rs.getString("bookingCheckIn"));
                cb.setBookingCheckOut(rs.getString("bookingCheckOut"));
                cb.setIsStatus(rs.getString("isStatus"));
                cb.setIsCheck(rs.getString("isCheck"));
                
                booking.add(cb);      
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
        return booking;
    }
    
    public Venuebooking queryBookingByIDForStaff(String id){
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        Venuebooking cb = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM VenueBooking WHERE bookingID=? AND NOT isStatus=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, id);
            pStmnt.setString(2,"delete");
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
              
            if(rs.next()){
                cb = new Venuebooking();
                
                cb.setBookingID(rs.getString("bookingID"));
                cb.setUsername(rs.getString("username"));
                cb.setFName(rs.getString("firstname"));
                cb.setLName(rs.getString("lastname"));
                cb.setBookingPhone(rs.getString("bookingPhone"));
                cb.setBookingEmail(rs.getString("bookingEmail"));
                cb.setBookingVenueID(rs.getString("venue_id"));
                cb.setBookingGuestNum(rs.getInt("bookingGuestNum"));
                cb.setBookingCost(rs.getInt("bookingFee"));
                cb.setBookingPurpose(rs.getString("bookingPurpose"));
                cb.setBookingDate(rs.getString("bookingDate"));
                cb.setStartTime(rs.getInt("bookStartTime"));
                cb.setEndTime(rs.getInt("bookEndTime"));
                
                cb.setBookingVenueName(rs.getString("bookingVenueName"));
                cb.setBookingStatus(rs.getString("bookingStatus"));
                
                cb.setBookingCheckIn(rs.getString("bookingCheckIn"));
                cb.setBookingCheckOut(rs.getString("bookingCheckOut"));
                cb.setIsStatus(rs.getString("isStatus"));
                cb.setIsCheck(rs.getString("isCheck")); 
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
            
    public boolean enableRecord(String id){
        boolean isDisable = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();  
           String preQueryStatement = "UPDATE VenueBooking SET isStatus=? WHERE bookingID=?";
           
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
           String preQueryStatement = "UPDATE VenueBooking SET isStatus=? WHERE bookingID=?";
           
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
    public boolean ConfirmRecord(String id){
            boolean isDisable = false;
            Connection cnnct = null;
            PreparedStatement pStmnt = null;

            try{
                cnnct = getConnection();  
                String preQueryStatement = "UPDATE VenueBooking SET BookingStatus='Waiting for payment' WHERE bookingID=?";  //, isCheck='yes'
                pStmnt = cnnct.prepareStatement(preQueryStatement);
                pStmnt.setString(1,id);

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
    
    public boolean ConfirmRecord2(String id){
            boolean isDisable = false;
            Connection cnnct = null;
            PreparedStatement pStmnt = null;

            try{
                cnnct = getConnection();  
                String preQueryStatement = "UPDATE VenueBooking SET BookingStatus='confirmed' WHERE bookingID=?";  //, isCheck='yes'
                pStmnt = cnnct.prepareStatement(preQueryStatement);
                pStmnt.setString(1,id);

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
    public boolean payByMember(String id){
            boolean isDisable = false;
            Connection cnnct = null;
            PreparedStatement pStmnt = null;

            try{
                cnnct = getConnection();  
                String preQueryStatement = "UPDATE VenueBooking SET BookingStatus='Already paid' WHERE bookingID=?";  //, isCheck='yes'
                pStmnt = cnnct.prepareStatement(preQueryStatement);
                pStmnt.setString(1,id);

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
    
    public boolean CheckIn(String id){
            boolean isDisable = false;
            Connection cnnct = null;
            PreparedStatement pStmnt = null;

            try{
                cnnct = getConnection();  
                String preQueryStatement = "UPDATE VenueBooking SET bookingCheckIn='yes' , bookingCheckOut='no', isCheck='Y' WHERE bookingID=?";
                pStmnt = cnnct.prepareStatement(preQueryStatement);
                pStmnt.setString(1,id);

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

    public boolean CheckOut(String id){
            boolean isDisable = false;
            Connection cnnct = null;
            PreparedStatement pStmnt = null;

            try{
                cnnct = getConnection();  
                String preQueryStatement = "UPDATE VenueBooking SET bookingCheckIn='yes',bookingCheckOut='yes' , isStatus='finished' WHERE bookingID=?";
                pStmnt = cnnct.prepareStatement(preQueryStatement);
                pStmnt.setString(1,id);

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
    
    public boolean editRecord(Venuebooking cb){
        boolean isEdit = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
           cnnct = getConnection();
           
           String nBookingID = cb.getBookingID();
           String nFName = cb.getFName();
           String nLName = cb.getLName();
           String nBookingPhone = cb.getBookingPhone();
           String nBookingEmail = cb.getBookingEmail();
           int nBookingGuestNum = cb.getBookingGuestNum();
           String nBookingPurpose = cb.getBookingPurpose();
           

           
           String preQueryStatement = "UPDATE Venuebooking SET "
                   + "firstname=?, lastname=?, bookingPhone=?, bookingEmail=?, bookingGuestNum=?, bookingPurpose=?"
                   + "WHERE bookingID = ?";
           
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,nFName);
           pStmnt.setString(2,nLName);
           pStmnt.setString(3,nBookingPhone);
           pStmnt.setString(4,nBookingEmail);
           pStmnt.setInt(5,nBookingGuestNum);
           pStmnt.setString(6,nBookingPurpose);
           pStmnt.setString(7,nBookingID);

   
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
    
    public int getTotalBooking(){
         int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "select COUNT(bookingID) FROM venuebooking WHERE bookingStatus='confirmed'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);

            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;
    }
    //String preQueryStatement = "select COUNT(bookingID) FROM venuebooking WHERE bookingStatus='confirmed'";

    public int getbookingID(){
       int count = 0;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT COUNT(bookingID) FROM venuebooking WHERE bookingCheckIn = 'Yes'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);

            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            while (rs.next()) {
                count = rs.getInt(1);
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
        return count;

    }
    
}
