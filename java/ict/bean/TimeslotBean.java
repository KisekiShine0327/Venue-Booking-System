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
public class TimeslotBean implements Serializable{
    private int timeId;
    private String username;
    private String bookingId;
    private String venue_Id;
    private String venueName;
    private String date;
    private int startTime;
    private int endTime;
    private String status;
    
    public TimeslotBean(){};
    
    public int getTimeId(){
        return timeId;
    }
    public String getUsername(){
        return username;
    }
    public String getBookingId(){
        return bookingId;
    }
    public String getVenue_Id(){
        return venue_Id;
    }
    public String getVenueName(){
        return venueName;
    }

    public String getDate(){
        return date;
    }
    
    public int getStartTime(){
        return startTime;
    }
    
    public int getEndTime(){
        return endTime;
    }
    
    public String getStatus(){
        return status;
    }
    
    
    
    public void setTimeId(int timeId){
        this.timeId = timeId;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setBookingId(String bookingId){
        this.bookingId = bookingId;
    }
    public void setVenue_Id(String venue_Id){
        this.venue_Id = venue_Id;
    }
    public void setVenueName(String venueName){
        this.venueName = venueName;
    }

    public void setDate(String date){
        this.date = date;
    }
    public void setStartTime(int startTime){
        this.startTime = startTime;
    } 
    public void setEndTime(int endTime){
        this.endTime = endTime;
    } 
    public void setStatus(String status){
        this.status = status;
    }
}
