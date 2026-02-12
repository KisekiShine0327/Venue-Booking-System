/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.db.TimeslotDb;
import ict.db.VenueBookingDb;
import ict.db.VenueDb;
import ict.db.VenueGuestDb;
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
 * @author user
 */
@WebServlet(name = "HandleReport", urlPatterns = {"/HandleReport"})
public class HandleReport extends HttpServlet {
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
            int getTuenMunNum = bookingDb.getTuenMun();
            int getShaTinNum =bookingDb.getShaTin();
            int getTsingYiNum=bookingDb.getTsingYi();
            int getLeeWaiLeeNum = bookingDb.getLeeWaiLee();
            int getChaiWanNum = bookingDb.getChaiWan();
            
            request.setAttribute("getTuenMunNum",getTuenMunNum); 
            request.setAttribute("getShaTinNum",getShaTinNum);
            request.setAttribute("getTsingYiNum",getTsingYiNum);
            request.setAttribute("getLeeWaiLeeNum",getLeeWaiLeeNum);
            request.setAttribute("getChaiWanNum",getChaiWanNum);
              
            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/Report.jsp");
            rd.forward(request, response);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
