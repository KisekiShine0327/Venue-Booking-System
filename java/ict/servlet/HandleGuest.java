/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;


import ict.db.*;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author s1919
 */
@WebServlet(name = "HandleGuest", urlPatterns = {"/HandleGuest"})
public class HandleGuest extends HttpServlet {
    
    private VenueBookingDb bookingDb;
    private VenueGuestDb guestDb;
    
    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        bookingDb = new VenueBookingDb(dbUrl, dbUser, dbPassword);
        guestDb = new VenueGuestDb(dbUrl, dbUser, dbPassword);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        init();
        String action = request.getParameter("action");
        
        if("add".equalsIgnoreCase(action)){
            String bid = request.getParameter("b_id");
            String role = request.getParameter("role1");
            String vid = request.getParameter("vid");
            String gName = request.getParameter("gName");
            String gEmail = request.getParameter("gEmail");
            String uri = "";
            
//            if(bid != null){
            guestDb.addRecord(vid, bid, gName, gEmail);


//            switch (role){
//                case "member":
//                    uri = "HandleBooking?action=getEditBookingByStaff&b_id="+bid;
//                    break;
//                case "staff":
//                    uri = "HandleBooking?action=getEditBookingByStaff&b_id="+bid;
//                    break;
//                case "senior":
//                    uri = "HandleBooking?action=getEditBookingByStaff&b_id="+bid;
//                    break;
//            } 


//                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+bid);  

            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/" +"HandleBooking?action=getEditBookingByStaff&b_id="+bid);
            rd.forward(request, response);
       
//        }  
//            response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+bid); 
            
        }else if("delete".equalsIgnoreCase(action)){
            String id = request.getParameter("id");    
            String bid = request.getParameter("bid");
            
            if(id != null){
                guestDb.deleteRecord(id);
                
                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+bid);   
                //time guest
       
            }
        }else if("deleteByMember".equalsIgnoreCase(action)){
            String id = request.getParameter("id");    
            String bid = request.getParameter("bid");
            
            if(id != null){
                guestDb.deleteRecord(id);
                
                response.sendRedirect("HandleBooking?action=getEditBookingByMember&b_id="+bid);   
                //time guest
       
            }
        }else if("changeStatus".equalsIgnoreCase(action)){
            String id = request.getParameter("id");
            String bid = request.getParameter("bid");
            String status = request.getParameter("status");
            
            if(id != null){
                switch(status){
                        case "normal":
                            guestDb.disableRecord(id);
                            break;
                        case "disable":
                            guestDb.enableRecord(id);
                            break;
                }  
                //time guest
                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+bid);         
            }
        }else if("addByMember".equalsIgnoreCase(action)){
            String bid = request.getParameter("b_id");
            String role = request.getParameter("role");
            String vid = request.getParameter("vid");
            String gName = request.getParameter("gName");
            String gEmail = request.getParameter("gEmail");
            String uri = "";

            guestDb.addRecord(vid, bid, gName, gEmail);

            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/" +"HandleBooking?action=getEditBookingByMember&b_id="+bid);
            rd.forward(request, response);
       
        }else if("checkForGuest".equalsIgnoreCase(action)){
            
            String id = request.getParameter("id");    
            String bid = request.getParameter("bid");
            
            if(id != null){
                guestDb.checkForGuest(id);
                
                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+bid);   
                //time guest
       
            }
        }
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }


}
