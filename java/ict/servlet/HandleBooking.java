/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ict.bean.*;
import ict.db.*;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;


@WebServlet(name = "HandleBooking", urlPatterns = {"/HandleBooking"})
public class HandleBooking extends HttpServlet {
    
    private VenueDb venueDb;
    private TimeslotDb timeDb;
    private VenueBookingDb bookingDb;
    private VenueGuestDb guestDb;
    
    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        venueDb = new VenueDb(dbUrl, dbUser, dbPassword);
        timeDb = new TimeslotDb(dbUrl, dbUser, dbPassword);
        bookingDb = new VenueBookingDb(dbUrl, dbUser, dbPassword);
        guestDb = new VenueGuestDb(dbUrl, dbUser, dbPassword);
    }


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            
        init();
        String action = request.getParameter("action");
        
        if("list".equalsIgnoreCase(action)){
            
            ArrayList<VenueInfo> venues = venueDb.queryVenue();
            request.setAttribute("venues", venues);
            
            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/booking.jsp");
            rd.forward(request, response);
            
            
        }else if("member_listRecord".equalsIgnoreCase(action)){
            
            String uname = request.getParameter("uname");
            
            ArrayList<Venuebooking> bookings = bookingDb.queryBookingForMember(uname);
            request.setAttribute("bookingsForMember", bookings);
            
            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/bookingRecord.jsp");
            rd.forward(request, response);
            
            
        }else if("getEditBookingByMember".equalsIgnoreCase(action)){
            String b_id = request.getParameter("b_id");
            
            if(b_id != null){
                
                Venuebooking bookings = bookingDb.queryBookingByIDForStaff(b_id);
                request.setAttribute("bHandle_member", bookings);
                
                ArrayList<venueGuest> guestList = guestDb.queryGuestByBID(b_id);
                request.setAttribute("bHandle_mGuest", guestList);
                
                RequestDispatcher rd;
                rd = getServletContext().getRequestDispatcher("/editBooking.jsp");
                rd.forward(request, response);
            }
            
        }else if("getAddBooking".equalsIgnoreCase(action)){
            
            String id = request.getParameter("id");
            
            if(id != null){
                
                VenueInfo venueinfo = venueDb.queryCustByID(id);
                request.setAttribute("addBookVenue", venueinfo);
                
                ArrayList<TimeslotBean> timesList = timeDb.queryTLotByVID(id);
                request.setAttribute("addBookTimeslist", timesList);
                
                RequestDispatcher rd;
                rd = getServletContext().getRequestDispatcher("/addBooking.jsp");
                rd.forward(request, response);
            }
            
        }else if("staff_list".equalsIgnoreCase(action)){
            
            ArrayList<Venuebooking> bookings = bookingDb.queryBookingForStaff();
            request.setAttribute("bookingsForStaff", bookings);
            
            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/staff_listBooking.jsp");
            rd.forward(request, response);
            
            
        }else if("getEditBookingByStaff".equalsIgnoreCase(action)){
            String b_id = request.getParameter("b_id");
            
            if(b_id != null){
                
                Venuebooking bookings = bookingDb.queryBookingByIDForStaff(b_id);
                request.setAttribute("bHandle_staff", bookings);
                
                ArrayList<venueGuest> guestList = guestDb.queryGuestByBID(b_id);
                request.setAttribute("bHandle_guest", guestList);
                
                RequestDispatcher rd;
                rd = getServletContext().getRequestDispatcher("/staff_editBooking.jsp");
                rd.forward(request, response);
            }
        }else if("changeStatus".equalsIgnoreCase(action)){
            String id = request.getParameter("id");
            String status = request.getParameter("status");
            
            if(id != null){
                switch(status){
                        case "normal":
                            bookingDb.disableRecord(id);
                            break;
                        case "disable":
                            bookingDb.enableRecord(id);
                            break;
                }  
                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+id);         
            }
            
        }else if("delete".equalsIgnoreCase(action)){
            String id = request.getParameter("id");     
            if(id != null){  
                bookingDb.deleteRecord(id);
                timeDb.deleteRecordByBookingId(id);
                response.sendRedirect("HandleBooking?action=staff_list"); 
            }      
        }else if("checkIn".equalsIgnoreCase(action)){
            String id = request.getParameter("id");
            if(id != null){
               bookingDb.CheckIn(id);
                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+id);
            }
        }else if("checkOut".equalsIgnoreCase(action)){
            String id = request.getParameter("id");
            if(id != null){
                bookingDb.CheckOut(id);
                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+id);
            }
        }else if("confirmRequest".equalsIgnoreCase(action)){
            String id = request.getParameter("id");
            String bookStatus = request.getParameter("bookStatus");
            
            if(id != null){
                
                
                switch (bookStatus) {
                    case "Waiting to Accept":
                        bookingDb.ConfirmRecord(id);
                        break;
                    case "Waiting for payment":
                        request.setAttribute("errorMsgForStaffEdit","User Unpaid!");
                        break;
                    case "Already paid":
                        bookingDb.ConfirmRecord2(id);
                        break;
                    case "confirmed":
                        request.setAttribute("errorMsgForStaffEdit","No need to confirm!");
                        break;
                    default:
                        break;
                }
                
                response.sendRedirect("HandleBooking?action=getEditBookingByStaff&b_id="+id);
            }
        }else if("getAddGuest".equalsIgnoreCase(action)){
            String id = request.getParameter("bid");
            String role = request.getParameter("role");
            String vid = request.getParameter("vid");
            if(id != null){
                
//                ArrayList<venueGuest> guestList = guestDb.queryGuestByBID(id);
//                request.setAttribute("bGuestEdit", guestList);
                request.setAttribute("bid_addGuest", id);
                request.setAttribute("role_addGuest", role);
                request.setAttribute("vid_addGuest", vid);
                
                
                
                
                RequestDispatcher rd;
                rd = getServletContext().getRequestDispatcher("/staff_editGuestForBook.jsp");
                rd.forward(request, response);
            }
        }else if("getAddGuestByMember".equalsIgnoreCase(action)){
            String id = request.getParameter("bid");
            String role = request.getParameter("role");
            String vid = request.getParameter("vid");
            if(id != null){
                
//                ArrayList<venueGuest> guestList = guestDb.queryGuestByBID(id);
//                request.setAttribute("bGuestEdit", guestList);
                request.setAttribute("bid_addGuest", id);
                request.setAttribute("role_addGuest", role);
                request.setAttribute("vid_addGuest", vid);

                RequestDispatcher rd;
                rd = getServletContext().getRequestDispatcher("/editGuset.jsp");
                rd.forward(request, response);
            }
        }else if("toPayment".equalsIgnoreCase(action)){     //new
            String bid = request.getParameter("bid");
            String cost = request.getParameter("cost");
            
            if(bid != null){
                request.setAttribute("bid_toPayment", bid);
                request.setAttribute("cost_toPayment", cost);
                
                RequestDispatcher rd;
                rd = getServletContext().getRequestDispatcher("/Payment.jsp");
                rd.forward(request, response);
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
