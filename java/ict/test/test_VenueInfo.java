/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.test;

import ict.db.VenueDb;

/**
 *
 * @author s1919
 */
public class test_VenueInfo {
    public static void main(String[] arg){
        String url = "jdbc:mysql://localhost:3306/itp4511_assignment";
        String username = "root";
        String password = "root";
        VenueDb venueDb = new VenueDb(url,username,password);
        
        venueDb.CreateVenueInfo();
        
        int num1 = 10000 + venueDb.getDbSize();
        String id = "v" + num1;

//        venueDb.addRecord("v10001","abc", "no", "" ,"hello", "Tuen Mun", 120, 500, 550, "https://cf.bstatic.com/xdata/images/hotel/square200/17364068.jpg?k=7ba72ac2bc90dafccc1adbfdb8a96341b7f2f4d3680272a61d7fe8622b38a2d9&o=");
//        venueDb.addRecord("v10002", "qwe","no","","hi", "Sha Tin", 80, 350, 400, "b");
        
//        venueDb.addRecord("v10003", "TY","no","","Hi", "Tsing Yi", 120, 400, 450, "https://images.unsplash.com/photo-1598928506311-c55ded91a20c?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=870&q=80%22");
//        venueDb.addRecord("v10004", "LWL","no","","Hi", "Lee Wai Lee", 150, 350, 500, "https://images.unsplash.com/photo-1473893604213-3df9c15611c0?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=871&q=80%22");
//        venueDb.addRecord("v10005", "CW","no","","Hi", "Chai Wan", 80, 250, 400, "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=870&q=80%22");
        
        venueDb.addRecord(id, "ST ep zone","no","","Hi", "Sha Tin", 60, 230, 350, "https://agendabrussels.imgix.net/004a2b71108438b08b4c2d39af2e4173770c6408.jpg");
                 
    }
}
