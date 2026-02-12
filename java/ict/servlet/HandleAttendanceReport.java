/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.db.VenueBookingDb;
import java.io.IOException;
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
@WebServlet(name = "HandleAttendanceReport", urlPatterns = {"/HandleAttendanceReport"})
public class HandleAttendanceReport extends HttpServlet {

    private VenueBookingDb bookingDb;
    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        
        bookingDb = new VenueBookingDb(dbUrl, dbUser, dbPassword);
        
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            init();
            int getTotal = bookingDb.getTotalBooking();
            int getBooking =bookingDb.getbookingID();
            
            
              request.setAttribute("getTotalBooking",getTotal); 
              request.setAttribute("getBookingNum",getBooking);
              
              
              
             RequestDispatcher rd;
             rd = getServletContext().getRequestDispatcher("/AttendanceReport.jsp");
             rd.forward(request, response);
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
