/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.bean.UserInfo;
import ict.db.UserDb;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author tony
 */
@WebServlet(name = "updateMemberAndStaffAccount", urlPatterns = {"/updateMemberAndStaffAccount"})
public class updateMemberAndStaffAccount extends HttpServlet {

    private UserDb db;
    
    public void init(){
        String dbUser = this.getServletContext().getInitParameter("dbUser");
        String dbPassword = this.getServletContext().getInitParameter("dbPassword");
        String dbUrl = this.getServletContext().getInitParameter("dbUrl");

        db = new UserDb(dbUrl, dbUser, dbPassword);

    }
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        init();
        String action = request.getParameter("action");
        
        if("seniorEdit".equalsIgnoreCase(action)){
        String username2 = request.getParameter("username");
        String password2 = request.getParameter("password");
        String f_name = request.getParameter("f_Name");
        String l_name = request.getParameter("l_Name");
        String email2 =  request.getParameter("email");
        String pNum = request.getParameter("pNum");
        String role2 = request.getParameter("role");
        
        
        
        UserInfo updateAcc = new UserInfo();
        updateAcc.setUsername(username2);
        updateAcc.setPassword(password2);
        updateAcc.setFirstName(f_name);
        updateAcc.setLastName(l_name);
        updateAcc.setEmail(email2);
        updateAcc.setPhoneNum(pNum);
        updateAcc.setRole(role2);
        db.editMemberAndStaffRecord(updateAcc);
        
        response.sendRedirect("ListAllAccount?action=adminAccount");
        }else if("staffEdit".equalsIgnoreCase(action)){
        String username2 = request.getParameter("username");
        String password2 = request.getParameter("password");
        String f_name = request.getParameter("f_Name");
        String l_name = request.getParameter("l_Name");
        String email2 =  request.getParameter("email");
        String pNum = request.getParameter("pNum");
        String role2 = request.getParameter("role");
        
        
        
        UserInfo updateAcc = new UserInfo();
        updateAcc.setUsername(username2);
        updateAcc.setPassword(password2);
        updateAcc.setFirstName(f_name);
        updateAcc.setLastName(l_name);
        updateAcc.setEmail(email2);
        updateAcc.setPhoneNum(pNum);
        updateAcc.setRole(role2);
        db.editMemberAndStaffRecord(updateAcc);
        
        response.sendRedirect("ListAllAccount?action=staffAccount");
        }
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
