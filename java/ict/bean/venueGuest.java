/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.bean;

import java.io.Serializable;

/**
 *
 * @author user
 */

public class venueGuest implements Serializable{
    private int guestID;
    private String venueID;
    private String bookingId;
    private String guestName;
    private String guestEmail;
    private String status;
    private String isCheck;
    
    public venueGuest(){};
    
    public int getGuestID(){
        return guestID;
    }
    public String getvenueID(){
        return venueID;
    }
    public String getBookingId(){
        return bookingId;
    }
    public String getGuestName(){
        return guestName;
    }
    public String getGuestEmail(){
        return guestEmail;
    }
    public String getStatus(){
        return status;
    }
    public String getIsCheck(){
        return isCheck;
    }
    
    public void setGuestID(int guestID){
        this.guestID = guestID;
    }
    public void setVenueID(String venueID){
        this.venueID = venueID;
    }
    public void setBookingId(String bookingId){
        this.bookingId = bookingId;
    }
    public void setGuestName(String guestName){
        this.guestName = guestName;
    }
    public void setGuestEmail(String guestEmail){
        this.guestEmail = guestEmail;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public void setIsCheck(String isCheck){
        this.isCheck = isCheck;
    }
    
}
