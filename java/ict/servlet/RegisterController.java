/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.db.UserDb;
import java.io.IOException;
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
@WebServlet(name = "RegisterController", urlPatterns = {"/RegisterController"})
public class RegisterController extends HttpServlet {

    private UserDb db;
    
    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        db = new UserDb(dbUrl, dbUser, dbPassword);

    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        init();
        String action = request.getParameter("action");

        if ("isMember".equals(action)) {
              doMemberRegister(request, response);
              
        } else if ("isStaff".equals(action)) {
               
        } else {
          response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED);
        }    
    }
    
    private void doMemberRegister(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("txt_username");
        String password = request.getParameter("txt_password");
        String firstName = request.getParameter("txt_firstname");
        String lastName = request.getParameter("txt_lastname");
        String phoneNum1 = request.getParameter("txt_phoneNum");
        String email = request.getParameter("txt_email");
        String role = "member";
        
        String targetURL;
        
        boolean isValid;
        isValid = db.addRecord(username, password, firstName, lastName, email, phoneNum1, role);

        if(isValid){
            targetURL = "register.jsp"; 
            request.setAttribute("successMsg","Register Successfully...! Please login"); //register success messeage
        }else {
            targetURL = "register.jsp";    //loginError
            request.setAttribute("failMsg","Register Not Successfully! Username Is Already Registered! Please login!");
        }
        
        RequestDispatcher rd;
        rd = getServletContext().getRequestDispatcher("/"+ targetURL);
        rd.forward(request, response);
    }
}
