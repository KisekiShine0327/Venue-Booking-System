/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.bean.TimeslotBean;
import ict.bean.VenueInfo;
import ict.db.TimeslotDb;
import ict.db.VenueDb;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(name = "HandleVenue", urlPatterns = {"/HandleVenue"})
public class HandleVenue extends HttpServlet {
    
    private VenueDb venueDb;
    private TimeslotDb timeDb;
    
    
    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        venueDb = new VenueDb(dbUrl, dbUser, dbPassword);
        timeDb = new TimeslotDb(dbUrl, dbUser, dbPassword);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        init();
        String action = request.getParameter("action");
        
        if("list".equalsIgnoreCase(action)){
            
            ArrayList<VenueInfo> venues = venueDb.queryVenueForStaff();
            request.setAttribute("staff_venues", venues);
            
            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/staff_listVenue.jsp");
            rd.forward(request, response);
            
        }else if("changeStatus".equalsIgnoreCase(action)){
            
            String id = request.getParameter("id");
            String status = request.getParameter("status");
            
            if(id != null){
                switch(status){
                        case "normal":
                            venueDb.disableRecord(id);
                            break;
                        case "disable":
                            venueDb.enableRecord(id);
                            break;
                }  
                response.sendRedirect("HandleVenue?action=list");         
            }
            
        }else if("delete".equalsIgnoreCase(action)){
            
            String id = request.getParameter("id");
            
            if(id != null){
                
                venueDb.deleteRecord(id);
                response.sendRedirect("HandleVenue?action=list");
                
                
            }
            
        }else if("getEditVenue".equalsIgnoreCase(action)){
            String id = request.getParameter("id");
            
            if(id != null){
                
                VenueInfo venueinfo = venueDb.queryCustByIDForStaff(id);
                request.setAttribute("vEdit", venueinfo);
                
                ArrayList<TimeslotBean> timeslot = timeDb.queryTLotByVIDForStaff(id);
                request.setAttribute("vTime", timeslot);
                
                RequestDispatcher rd;
                rd = getServletContext().getRequestDispatcher("/staff_editVenue.jsp");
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
