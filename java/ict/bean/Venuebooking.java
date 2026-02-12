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
public class Venuebooking implements Serializable{
    private String bookingID;
    private String username;
    private String fName;
    private String lName;
    
    private String bookingPhone;
    private String bookingEmail;
    private String bookingVenueID;
    
    
    private int bookingGuestNum;
    private int bookingCost;
    private String bookingPurpose;
    private String bookingDate;
    private int startTime;
    private int endTime;
    private String bookingVenueName;
    private String bookingStatus;
    
    private String bookingCheckIn;
    private String bookingCheckOut;
    private String isStatus;
    private String isCheck;
    
    public Venuebooking(){};
    
    public String getBookingID(){
        return bookingID;
    }
    public String getUsername(){
        return username;
    }
    public String getFName(){
        return fName;
    }
    public String getLName(){
        return lName;
    }
    public String getBookingPhone(){
        return bookingPhone;
    }
    public String getBookingEmail(){
        return bookingEmail;
    }
    public String getBookingVenueID(){
        return bookingVenueID;
    }
    public int getBookingGuestNum(){
        return bookingGuestNum;
    }
    public int getBookingCost(){
        return bookingCost;
    }
    public String getBookingPurpose(){
        return bookingPurpose;
    }
    public String getBookingDate(){
        return bookingDate;
    }
    public int getStartTime(){
        return startTime;
    }
    public int getEndTime(){
        return endTime;
    }
    public String getBookingVenueName(){
        return bookingVenueName;
    }
    public String getBookingStatus(){
        return bookingStatus;
    }

    public String getBookingCheckIn(){
        return bookingCheckIn;
    }
    public String getBookingCheckOut(){
        return bookingCheckOut;
    }
    public String getIsStatus(){
        return isStatus;
    }
    public String getIsCheck(){
        return isCheck;
    }
    
    
    public void setBookingID(String bookingID){
        this.bookingID = bookingID;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setFName(String fName){
        this.fName = fName;
    }
    public void setLName(String lName){
        this.lName = lName;
    }
    public void setBookingPhone(String bookingPhone){
        this.bookingPhone = bookingPhone;
    }
    public void setBookingEmail(String bookingEmail){
        this.bookingEmail = bookingEmail;
    }
    public void setBookingVenueID(String bookingVenueID){
        this.bookingVenueID = bookingVenueID;
    }
    public void setBookingGuestNum(int bookingGuestNum){
        this.bookingGuestNum = bookingGuestNum;
    }
    public void setBookingCost(int bookingCost){
        this.bookingCost = bookingCost;
    }
    public void setBookingPurpose(String bookingPurpose){
        this.bookingPurpose = bookingPurpose;
    }
    public void setBookingDate(String bookingDate){
        this.bookingDate = bookingDate;
    }
    public void setStartTime(int startTime){
        this.startTime = startTime;
    }
    public void setEndTime(int endTime){
        this.endTime = endTime;
    }
    public void setBookingVenueName(String bookingVenueName){
        this.bookingVenueName = bookingVenueName;
    }
    public void setBookingStatus(String bookingStatus){
        this.bookingStatus = bookingStatus;
    }

    public void setBookingCheckIn(String bookingCheckIn){
        this.bookingCheckIn =bookingCheckIn;
    }
    public void setBookingCheckOut(String bookingCheckOut){
        this.bookingCheckOut = bookingCheckOut;
    }
    public void setIsStatus(String isStatus){
        this.isStatus = isStatus;
    }
    public void setIsCheck(String isCheck){
        this.isCheck = isCheck;
    }
}
