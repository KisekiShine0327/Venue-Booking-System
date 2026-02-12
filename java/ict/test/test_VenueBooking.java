/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.test;

import ict.db.VenueBookingDb;

/**
 *
 * @author s1919
 */
public class test_VenueBooking {
    public static void main(String[] arg){
        String url = "jdbc:mysql://localhost:3306/itp4511_assignment";
        String username = "root";
        String password = "root";
        VenueBookingDb booking = new VenueBookingDb(url,username,password);
        booking.CreateVenueBooking();
    }
}
