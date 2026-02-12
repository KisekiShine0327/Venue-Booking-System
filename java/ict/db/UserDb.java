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
 * @author s1919
 */
public class UserDb {
    
    public String url ="";
    public String username ="";
    public String password = "";
    
    public UserDb(String url,String username,String password){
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
    
    public boolean isValidUser(String user, String pwd){
        boolean isValid = false;
        
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM USERINFO WHERE\n" + "username=? and password=? and status=?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, user);
            pStmnt.setString(2, pwd);
            pStmnt.setString(3, "normal");
            
            ResultSet rs = null;
            rs = pStmnt.executeQuery();
            if (rs.next()) {
                isValid = true;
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
        
        return isValid;
    }
    
    public void CreateUserInfo(){
        Statement stmnt  = null;
        Connection cnnct = null;
        
        try{
            cnnct = getConnection();
            stmnt = cnnct.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS userInfo ("
                    + "username varchar(25) NOT NULL,"
                    + "password varchar(10) NOT NULL,"
                    + "firstName varchar(30) NOT NULL,"
                    + "lastName varchar(30) NOT NULL,"
                    + "email varchar(30) NOT NULL,"
                    + "phoneNum varchar(30) NOT NULL,"
                    + "role varchar(30) NOT NULL,"
                    + "status varchar(30) NOT NULL,"
                    + "PRIMARY KEY (username)"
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
    
    
    public boolean addRecord(String username, String password, String firstName, String lastName, String email, String phoneNum, String role){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        boolean isSuccess = false;
   
        try{
           cnnct = getConnection();
           String preQueryStatement = "INSERT INTO userinfo VALUES (?,?,?,?,?,?,?,?)";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           
           pStmnt.setString(1,username);
           pStmnt.setString(2,password);
           pStmnt.setString(3,firstName);
           pStmnt.setString(4,lastName);
           pStmnt.setString(5,email);
           pStmnt.setString(6,phoneNum);
           pStmnt.setString(7,role);
           pStmnt.setString(8,"normal");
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
    
    public UserInfo queryCustByUName(String username){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        UserInfo cb = null;
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM USERINFO WHERE username =?";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
            pStmnt.setString(1, username);
            
            ResultSet rs= null;
            rs = pStmnt.executeQuery();     
            if(rs.next()){
                cb = new UserInfo();
                cb.setUsername(username);
                cb.setPassword(rs.getString("password"));
                
                cb.setFirstName(rs.getString("firstName"));
                cb.setLastName(rs.getString("lastName"));
                
                cb.setEmail(rs.getString("email"));
                cb.setPhoneNum(rs.getString("phoneNum"));
                cb.setRole(rs.getString("role"));
                cb.setStatus(rs.getString("status"));
                
                System.out.println("Username: "+rs.getString("username"));
                System.out.println("Role: "+rs.getString("role"));
                System.out.println("Status: "+rs.getString("status"));
                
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
    
    public ArrayList<UserInfo> queryUser(){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        ArrayList<UserInfo>userinfo = null;
        UserInfo userdb = null;
        
        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM USERINFO WHERE status='normal'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);
           
            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            userinfo = new ArrayList<UserInfo>();
            while(rs.next()){
                userdb = new UserInfo();
                userdb.setUsername(rs.getString("username"));
                userdb.setPassword(rs.getString("password"));
                userdb.setFirstName(rs.getString("firstName"));
                userdb.setLastName(rs.getString("lastName"));
                userdb.setEmail(rs.getString("email"));
                userdb.setPhoneNum(rs.getString("phoneNum"));
                userdb.setRole(rs.getString("role"));
                userinfo.add(userdb);
                
                 
                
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
        return userinfo;
    }

    public ArrayList<UserInfo> queryNotSeniorUser(){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;

        ArrayList<UserInfo>userinfo = null;
        UserInfo userdb = null;

        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM USERINFO WHERE NOT status='deleted'AND role !='senior'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);

            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            userinfo = new ArrayList<UserInfo>();
            while(rs.next()){
                userdb = new UserInfo();
                userdb.setUsername(rs.getString("username"));
                userdb.setPassword(rs.getString("password"));
                userdb.setFirstName(rs.getString("firstName"));
                userdb.setLastName(rs.getString("lastName"));
                userdb.setEmail(rs.getString("email"));
                userdb.setPhoneNum(rs.getString("phoneNum"));
                userdb.setRole(rs.getString("role"));
                userdb.setStatus(rs.getString("status"));
                userinfo.add(userdb);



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
        return userinfo;
    }
    
    public ArrayList<UserInfo> queryMemberUser(){
        Connection cnnct = null;
        PreparedStatement pStmnt = null;

        ArrayList<UserInfo>userinfo = null;
        UserInfo userdb = null;

        try{
            cnnct = getConnection();
            String preQueryStatement = "SELECT * FROM USERINFO WHERE NOT status='deleted'AND role ='member'";
            pStmnt = cnnct.prepareStatement(preQueryStatement);

            ResultSet rs= null;
            rs = pStmnt.executeQuery();
            userinfo = new ArrayList<UserInfo>();
            while(rs.next()){
                userdb = new UserInfo();
                userdb.setUsername(rs.getString("username"));
                userdb.setPassword(rs.getString("password"));
                userdb.setFirstName(rs.getString("firstName"));
                userdb.setLastName(rs.getString("lastName"));
                userdb.setEmail(rs.getString("email"));
                userdb.setPhoneNum(rs.getString("phoneNum"));
                userdb.setRole(rs.getString("role"));
                userdb.setStatus(rs.getString("status"));
                userinfo.add(userdb);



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
        return userinfo;
    }
//    
//     public ArrayList<CustomerBean> queryCustByName(String name){
//        Connection cnnct = null;
//        PreparedStatement pStmnt = null;
//        ArrayList<CustomerBean>customers = null;
//        CustomerBean cb = null;
//        try{
//            cnnct = getConnection();
//            String preQueryStatement = "SELECT * FROM CUSTOMER WHERE Name =?";
//            pStmnt = cnnct.prepareStatement(preQueryStatement);
//            pStmnt.setString(1, name);
//            ResultSet rs= null;
//            rs = pStmnt.executeQuery();
//            customers = new ArrayList<>();
    
//            if(rs.next()){
//                cb = new CustomerBean();
//                cb.setCustId(rs.getString("CustId"));
//                cb.setName(rs.getString("Name"));
//                cb.setAge(rs.getInt("Age"));
//                cb.setTel(rs.getString("Tel"));
//                customers.add(cb);
//                
//                 
//                
//            }
//            pStmnt.close();
//            cnnct.close();
//        }catch(SQLException ex){
//            while(ex !=null){
//                ex.printStackTrace();
//                ex = ex.getNextException();
//            }
//        }catch(IOException ex){
//            ex.printStackTrace();
//        }
//        return customers;
//    }
//     
//     public ArrayList<CustomerBean> queryCust(){
//        Connection cnnct = null;
//        PreparedStatement pStmnt = null;
//        
//        ArrayList<CustomerBean>customers = null;
//        CustomerBean cb = null;
//        
//        try{
//            cnnct = getConnection();
//            String preQueryStatement = "SELECT * FROM CUSTOMER ";
//            pStmnt = cnnct.prepareStatement(preQueryStatement);
//           
//            ResultSet rs= null;
//            rs = pStmnt.executeQuery();
//            customers = new ArrayList<CustomerBean>();
//            while(rs.next()){
//                cb = new CustomerBean();
//                cb.setCustId(rs.getString("CustId"));
//                cb.setName(rs.getString("Name"));
//                cb.setAge(rs.getInt("Age"));
//                cb.setTel(rs.getString("Tel"));
//                customers.add(cb);
//                
//                 
//                
//            }
//            pStmnt.close();
//            cnnct.close();
//        }catch(SQLException ex){
//            while(ex !=null){
//                ex.printStackTrace();
//                ex = ex.getNextException();
//            }
//        }catch(IOException ex){
//            ex.printStackTrace();
//        }
//        return customers;
//    }
//     
//     public ArrayList<CustomerBean> queryCustByTel(String tel){
//        Connection cnnct = null;
//        PreparedStatement pStmnt = null;
//        ArrayList<CustomerBean>customers = null;
//        CustomerBean cb = null;
//        try{
//            cnnct = getConnection();
//            String preQueryStatement = "SELECT * FROM CUSTOMER WHERE Tel =?";
//            pStmnt = cnnct.prepareStatement(preQueryStatement);
//            pStmnt.setString(1, tel);
//            ResultSet rs= null;
//            rs = pStmnt.executeQuery();
//            customers = new ArrayList<>();
//            if(rs.next()){
//                cb = new CustomerBean();
//                cb.setCustId(rs.getString("CustId"));
//                cb.setName(rs.getString("Name"));
//                cb.setAge(rs.getInt("Age"));
//                cb.setTel(rs.getString("Tel"));
//                customers.add(cb);
//                
//                 
//                
//            }
//            pStmnt.close();
//            cnnct.close();
//        }catch(SQLException ex){
//            while(ex !=null){
//                ex.printStackTrace();
//                ex = ex.getNextException();
//            }
//        }catch(IOException ex){
//            ex.printStackTrace();
//        }
//        return customers;
//    }
//     
public boolean delRecord(String username){
        boolean isEdit = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;

        try{
           cnnct = getConnection();
           String preQueryStatement = "UPDATE USERINFO SET status='deleted' WHERE username =?";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,username);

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

public boolean editRecord(UserInfo db){
        boolean isEdit = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;
        
        
        try{
           cnnct = getConnection();
           String preQueryStatement = "UPDATE USERINFO SET password=?, firstName=?, lastName=?, email=?, phoneNum=? WHERE username =?";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,db.getPassword());
           pStmnt.setString(2,db.getFirstName());
           pStmnt.setString(3,db.getLastName());
           pStmnt.setString(4,db.getEmail());
           pStmnt.setString(5,db.getPhoneNum());
           pStmnt.setString(6,db.getUsername());
   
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

    public boolean editMemberAndStaffRecord(UserInfo db){
        boolean isEdit = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;


        try{
           cnnct = getConnection();
           String preQueryStatement = "UPDATE USERINFO SET password=?, firstName=?, lastName=?, email=?, phoneNum=?, role=? WHERE username =?";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,db.getPassword());
           pStmnt.setString(2,db.getFirstName());
           pStmnt.setString(3,db.getLastName());
           pStmnt.setString(4,db.getEmail());
           pStmnt.setString(5,db.getPhoneNum());
           pStmnt.setString(6,db.getRole());
           pStmnt.setString(7,db.getUsername());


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
//    
//    public void dropCustTable(){
//        Connection cnnct = null;
//        Statement Stmnt = null;
//        
//        try{
//           cnnct = getConnection();
//           Stmnt = cnnct.createStatement();
//           
//           Stmnt.execute("DROP TABLE CUSTOMER");
//           
//        
//   
//          
//           Stmnt.close();
//           cnnct.close();
//           
//        }catch(SQLException ex){
//            while(ex != null){
//                ex.printStackTrace();
//                ex = ex.getNextException();
//            }
//        }catch(IOException ex){
//            ex.printStackTrace();
//        }
//    }
    public boolean disableRecord(String username){
        boolean isEdit = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;

        try{
           cnnct = getConnection();
           String preQueryStatement = "UPDATE USERINFO SET status='disable' WHERE username =?";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,username);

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
    public boolean enableRecord(String username){
        boolean isEdit = false;
        Connection cnnct = null;
        PreparedStatement pStmnt = null;

        try{
           cnnct = getConnection();
           String preQueryStatement = "UPDATE USERINFO SET status='normal' WHERE username =?";
           pStmnt = cnnct.prepareStatement(preQueryStatement);
           pStmnt.setString(1,username);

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
    
    
    
    
}
