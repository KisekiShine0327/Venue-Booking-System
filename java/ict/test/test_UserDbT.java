/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.test;
import ict.db.*;

/**
 *
 * @author s1919
 */
public class test_UserDbT {
    public static void main(String[] arg){
        String url = "jdbc:mysql://localhost:3306/itp4511_assignment";
        String username = "root";
        String password = "root";
        UserDb userDb = new UserDb(url,username,password);
        userDb.CreateUserInfo();
        
        userDb.addRecord("Peter123","Qwe12345","Peter", "Chan", "peter123@gmail.com" ,"98991234", "staff");
        userDb.addRecord("Nancy123", "Qwe12346","Nancy", "Chan", "Nancy123@gmail.com", "98991235", "member");
             
                
    }
    
    
}
