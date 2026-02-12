/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.bean.UserInfo;
import ict.db.UserDb;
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
@WebServlet(name = "SeniorHandleUser", urlPatterns = {"/SeniorHandleUser"})
public class SeniorHandleUser extends HttpServlet {

    private UserDb db;

    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        db = new UserDb(dbUrl, dbUser, dbPassword);

    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if("delete".equalsIgnoreCase(action)){
            String username = request.getParameter("username");
            if(username != null){
                boolean isDeleted = db.delRecord(username);

                response.sendRedirect("ListAllAccount?action=adminAccount");
            }
        }else if ("getEditUser".equalsIgnoreCase(action)) {
            String editUser = request.getParameter("username");
            if (editUser != null) {

            UserInfo user = db.queryCustByUName(editUser);

            request.setAttribute("EditUser", user);

            RequestDispatcher rd;
            rd = request.getRequestDispatcher("senior_EditUser.jsp");
            rd.forward(request, response);
            } 
        }else if("Userdelete".equalsIgnoreCase(action)){
            String username = request.getParameter("username");
            if(username != null){
                boolean isDeleted = db.delRecord(username);

                response.sendRedirect("ListAllAccount?action=staffAccount");
            }
        }else if ("UsergetEditUser".equalsIgnoreCase(action)) {
            String editUser = request.getParameter("username");
            if (editUser != null) {

            UserInfo user = db.queryCustByUName(editUser);

            request.setAttribute("EditUser", user);

            RequestDispatcher rd;
            rd = request.getRequestDispatcher("staff_EditUser.jsp");
            rd.forward(request, response);
            } 
       }else if("changeStatus".equalsIgnoreCase(action)){
            String username = request.getParameter("username");
            String status = request.getParameter("status");
            
            if(username != null){
                switch(status){
                        case "normal":
                            db.disableRecord(username);
                            break;
                        case "disable":
                            db.enableRecord(username);
                            break;
                }  
                response.sendRedirect("ListAllAccount?action=staffAccount");        
            }
            
        }else if("AdminChangeStatus".equalsIgnoreCase(action)){
            
            String username = request.getParameter("username");
            String status = request.getParameter("status");
            
            if(username != null){
                switch(status){
                        case "normal":
                            db.disableRecord(username);
                            break;
                        case "disable":
                            db.enableRecord(username);
                            break;
                }  
                response.sendRedirect("ListAllAccount?action=adminAccount");       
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
