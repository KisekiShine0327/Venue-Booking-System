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
public class CheckTableBean implements Serializable{
    private int checkId;
    private String username;
    private String bookingId;
    private String venue_id;
    private String venueName;
    private String checkDate;
    private String checkInTime;
    private String checkOutTime;
    private String comment;
    private String staffName;
    private String commentForStaff;
    private String isFinish;
    private String status;
    
    public CheckTableBean(){};
    
    public int getCheckId(){
        return checkId;
    }
    public String getUsername(){
        return username;
    }
    public String getBookingId(){
        return bookingId;
    }
    
    public String getVenue_id(){
        return venue_id;
    }
    
    public String getVenueName(){
        return venueName;
    }
    public String getCheckDate(){
        return checkDate;
    }
    public String getCheckInTime(){
        return checkInTime;
    }
    public String getCheckOutTime(){
        return checkOutTime;
    }
    public String getComment(){
        return comment;
    }
    public String getCommentForStaff(){
        return commentForStaff;
    }
    public String getStaffName(){
        return staffName;
    }
    public String getIsFinish(){
        return isFinish;
    }
    public String getStatus(){
        return status;
    }
    
    public void setCheckId(int checkId){
        this.checkId = checkId;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setBookingId(String bookingId){
        this.bookingId = bookingId;
    }
    
    public void setVenue_id(String venue_id){
        this.venue_id = venue_id;
    }
    
    public void setVenueName(String venueName){
        this.venueName = venueName;
    }
    public void setCheckDate(String checkDate){
        this.checkDate = checkDate;
    }
    public void setCheckInTime(String checkInTime){
        this.checkInTime = checkInTime;
    }
    public void setCheckOutTime(String checkOutTime){
        this.checkOutTime = checkOutTime;
    }
    public void setComment(String comment){
        this.comment = comment;
    }
    public void setStaffName(String staffName){
        this.staffName = staffName;
    }
    public void setCommentForStaff(String commentForStaff){
        this.commentForStaff = commentForStaff;
    }
    public void setIsFinish(String isFinish){
        this.isFinish = isFinish;
    }
    public void setStatus(String status){
        this.status = status;
    }
    
}
