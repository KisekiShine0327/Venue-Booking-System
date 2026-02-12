/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.test;

import ict.bean.venueGuest;
import ict.db.VenueGuestDb;


/**
 *
 * @author user
 */
public class test_GuestDb {
     public static void main(String[] arg){
        String url = "jdbc:mysql://localhost:3306/itp4511_assignment";
        String username = "root";
        String password = "root";
        VenueGuestDb guest = new VenueGuestDb(url,username,password);
        
        guest.CreateVenueGuest();
        
//        guest.addRecord("v10005", "b10001", "Tony", "Tony@gmail.com");
    }
}
