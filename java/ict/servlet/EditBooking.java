/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.bean.*;
import ict.db.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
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
@WebServlet(name = "EditBooking", urlPatterns = {"/EditBooking"})
public class EditBooking extends HttpServlet {
    
    private VenueDb venueDb;
    private VenueBookingDb bookDb;
    private TimeslotDb timeDb;
    private VenueGuestDb guestDb;
    
    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        venueDb = new VenueDb(dbUrl, dbUser, dbPassword);
        bookDb = new VenueBookingDb(dbUrl, dbUser, dbPassword);
        timeDb = new TimeslotDb(dbUrl, dbUser, dbPassword);
        guestDb = new VenueGuestDb(dbUrl, dbUser, dbPassword);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        init();
        String action = request.getParameter("action");
        
        if("add".equalsIgnoreCase(action)){
            int num1 = 10000 + bookDb.getDbSize();
            String booking_id = "b" + num1;
            String username = request.getParameter("username");
            String lName = request.getParameter("c_lName");
            String fName = request.getParameter("c_fName");
            String phone = request.getParameter("c_phone");
            String email = request.getParameter("c_email");
            String venue_id = request.getParameter("v_id");
            int guestNo = Integer.parseInt(request.getParameter("c_guestNo"));
            int bookingFee = Integer.parseInt(request.getParameter("c_fee1"));
            String purpose = request.getParameter("c_purpose");
            String bookDate = request.getParameter("c_bookDate");
            int startTime = Integer.parseInt(request.getParameter("st_hidden"));
            int endTime = Integer.parseInt(request.getParameter("et_hidden"));
            String venue_Name = request.getParameter("c_vName");
            String requestStatus = "Waiting to Accept";
            String isStatus = "normal";
            String isCheck = "N";
            
            
            bookDb.addRecord(booking_id, username, lName, fName, phone,email, venue_id, guestNo,bookingFee, purpose, bookDate, startTime, endTime, venue_Name,requestStatus, isStatus, isCheck); //booking_id, username, lName, fName, phone, email, venue_id, guestNo, bookingFee, purpose, bookDate, startTime, endTime, venue_Name, requestStatus,isStatus, isCheck
            timeDb.addRecord(username, booking_id, venue_id, venue_Name, bookDate, startTime, endTime, "booking");
            
            for(int i=1; i<=guestNo; i++){
                guestDb.addRecord(venue_id,booking_id, request.getParameter("guestName"+i), request.getParameter("guestEmail"+i));
            }
            
            response.sendRedirect("HandleBooking?action=list");
// 
//                RequestDispatcher rd;
//                rd = getServletContext().getRequestDispatcher("/booking.jsp");
//                rd.forward(request, response);

            
        }else if("edit".equalsIgnoreCase(action)){
            String uname = request.getParameter("username");
            
            String bid = request.getParameter("b_id");
            String fName = request.getParameter("fName");
            String lName = request.getParameter("lName");
            String phone = request.getParameter("phone");
            String email = request.getParameter("email");
            String purpose = request.getParameter("purpose");
            int guestNo = Integer.parseInt(request.getParameter("guestNo"));
            
            Venuebooking vb = new Venuebooking();
            vb.setBookingID(bid);
            vb.setFName(fName);
            vb.setLName(lName);
            vb.setBookingPhone(phone);
            vb.setBookingEmail(email);
            vb.setBookingPurpose(purpose);
            vb.setBookingGuestNum(guestNo);
            
            bookDb.editRecord(vb);
            for(int i=1; i<=guestNo; i++){
                guestDb.editRecord(request.getParameter("gId"+i), request.getParameter("gName"+i), request.getParameter("gEmail"+i));
            }
            
            response.sendRedirect("HandleBooking?action=member_listRecord&uname=" + uname);
            
        }else if("editByStaff".equalsIgnoreCase(action)){
            String bid = request.getParameter("b_id");
            String fName = request.getParameter("fName");
            String lName = request.getParameter("lName");
            String phone = request.getParameter("phone");
            String email = request.getParameter("email");
            String purpose = request.getParameter("purpose");
            int guestNo = Integer.parseInt(request.getParameter("guestNo"));
            
            Venuebooking vb = new Venuebooking();
            vb.setBookingID(bid);
            vb.setFName(fName);
            vb.setLName(lName);
            vb.setBookingPhone(phone);
            vb.setBookingEmail(email);
            vb.setBookingPurpose(purpose);
            vb.setBookingGuestNum(guestNo);
            
            bookDb.editRecord(vb);
            for(int i=1; i<=guestNo; i++){
                guestDb.editRecord(request.getParameter("gId"+i), request.getParameter("gName"+i), request.getParameter("gEmail"+i));
            }
            
            response.sendRedirect("HandleBooking?action=staff_list");
        }else if("pay".equalsIgnoreCase(action)){
            
            String bid = request.getParameter("b_id");
            int cost = Integer.parseInt(request.getParameter("pAmount"));
            int pay = Integer.parseInt(request.getParameter("pPay"));
            
            if(cost > pay){
                request.setAttribute("errorMsg_payment","Please pay enough!");
                
                response.sendRedirect("Payment.jsp"); 
            }else{
                request.setAttribute("errorMsg_payment","");
                bookDb.payByMember(bid);
                response.sendRedirect("HandleBooking?action=getEditBookingByMember&b_id="+bid); 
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
