/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.bean;

import java.io.Serializable;

public class VenueInfo implements Serializable {

    private String venue_id;
    private String venueName;
    private String vType;
    private String vCharge;
    private String venueDescription;
    private String venueLocation;
    private int venueCapacity;
    private int venuePrice;
    private int NextYearPrice;
    private String venueImage;
    private String status;

    public VenueInfo(){
        
    }
    
    public String getVenue_id(){
        return venue_id;
    }
    
    public void setVenue_id(String venue_id){
        this.venue_id = venue_id;
    }
    
    public String getVenueName(){
        return venueName;
    }
    
    public void setVenueName(String venueName){
        this.venueName = venueName;
    }
    
    public String getVType(){
        return vType;
    }
    
    public void setVType(String vType){
        this.vType = vType;
    }
    
    public String getVCharge(){
        return vCharge;
    }
    
    public void setVCharge(String vCharge){
        this.vCharge = vCharge;
    }

    public String getVenueDescription(){
        return venueDescription;
    }
    
    public void setVenueDescription(String venueDescription){
        this.venueDescription = venueDescription;
    }
    
    public String getVenueLocation(){
        return venueLocation;
    }
    
    public void setVenueLocation(String venueLocation){
        this.venueLocation = venueLocation;
    }
    
    
    
    public int getVenueCapacity(){
        return venueCapacity;
    }
    
    public void setVenueCapacity(int venueCapacity){
        this.venueCapacity = venueCapacity;
    }
    
    public int getVenuePrice(){
        return venuePrice;
    }
    
    public void setVenuePrice(int venuePrice){
        this.venuePrice = venuePrice;
    }
    
    public int getNextYearPrice(){
        return NextYearPrice;
    }
    
    public void setNextYearPrice(int NextYearPrice){
        this.NextYearPrice = NextYearPrice;
    }        
    
    public String getVenueImage(){
        return venueImage;
    }
    
    public void setVenueImage(String venueImage){
        this.venueImage = venueImage;
    }
    
    public String getStatus(){
        return status;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
    
    
    
}
