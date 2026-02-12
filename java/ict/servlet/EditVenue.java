/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.db.*;
import ict.bean.*;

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
@WebServlet(name = "EditVenue", urlPatterns = {"/EditVenue"})
public class EditVenue extends HttpServlet {
    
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
        
        if("add".equalsIgnoreCase(action)){
            
            int num1 = 10000 + venueDb.getDbSize();
            String id = "v" + num1;
            String name = request.getParameter("name");
            String typeOf = request.getParameter("typeOf");
            String charge = request.getParameter("charge");
            String description = request.getParameter("description");
            String location = request.getParameter("location"); 
            int capacity = Integer.parseInt(request.getParameter("capacity"));
            int fee = Integer.parseInt(request.getParameter("fee"));
            int nextYearFee = Integer.parseInt(request.getParameter("nextYearFee"));
            String img = request.getParameter("img"); 
            
            venueDb.addRecord(id, name, typeOf, charge, description, location, capacity, fee, nextYearFee, img);
//            venueDb.addRecord("v10005", "CW","no","","Hi", "Chai Wan", 80, 250, 400, "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=870&q=80%22");
        
            response.sendRedirect("HandleVenue?action=list");
            
        }else if("edit".equalsIgnoreCase(action)){
            
            String id = request.getParameter("id");
            String name = request.getParameter("name");
            String typeOf = request.getParameter("typeOf");
            String charge = request.getParameter("charge");
            String description = request.getParameter("description");
            String location = request.getParameter("location"); 
            int capacity = Integer.parseInt(request.getParameter("capacity"));
            int fee = Integer.parseInt(request.getParameter("fee"));
            int nextYearFee = Integer.parseInt(request.getParameter("nextYearFee"));
            String img = request.getParameter("img"); 
            String status = request.getParameter("status"); 
            
            VenueInfo cb = new VenueInfo();
            //CustomerBean cb = (CustomerBean)request.getAttribute("c");
            cb.setVenue_id(id);
            cb.setVenueName(name);
            cb.setVType(typeOf);
            cb.setVCharge(charge);
            cb.setVenueDescription(description);
            cb.setVenueLocation(location);
            cb.setVenueCapacity(capacity);
            cb.setVenuePrice(fee);
            cb.setNextYearPrice(nextYearFee);
            cb.setVenueImage(img);
            cb.setStatus(status);
            
            venueDb.editRecord(cb);
            
            response.sendRedirect("HandleVenue?action=list");
            
            
        }else if("getAddTimeslot".equalsIgnoreCase(action)){
            String vid = request.getParameter("vid");
            
            ArrayList<TimeslotBean> timesList = timeDb.queryTLotByVID(vid);
            request.setAttribute("editVTimeslist", timesList);
            
            request.setAttribute("tVid", vid);
            
            RequestDispatcher rd;
            rd = getServletContext().getRequestDispatcher("/staff_editTimeslotForV.jsp");
            rd.forward(request, response);
        
        }else if("deleteForTime".equalsIgnoreCase(action)){
            String tid = request.getParameter("tid");
            String vid= request.getParameter("vid");
            
            timeDb.deleteRecord(tid);
            response.sendRedirect("HandleVenue?action=getEditVenue&id="+vid);
  
        
        }else if("changeStatusForTime".equalsIgnoreCase(action)){
            
            String tid = request.getParameter("tid");
            String status = request.getParameter("tStatus");
            String vid= request.getParameter("vid");
            
            switch(status){
                case "normal":
                    timeDb.disableRecord(tid);
                    break;
                case "disable":
                    timeDb.enableRecord(tid);
                    break;
            }
            
            response.sendRedirect("HandleVenue?action=getEditVenue&id="+vid);
        
        }else if("addTimeslotForV".equalsIgnoreCase(action)){
            
            String bookDate = request.getParameter("bookDate");
            String vid = request.getParameter("vid");
            int st = Integer.parseInt(request.getParameter("st_hidden"));
            int et = Integer.parseInt(request.getParameter("et_hidden"));
            
            String empty = null;
            timeDb.addRecord(empty, empty, vid, empty, bookDate, st, et, "disable");
            response.sendRedirect("HandleVenue?action=getEditVenue&id="+vid);
            
        }else{
            PrintWriter out = response.getWriter();
            out.println("No such action!!!");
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
