/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ict.servlet;

import ict.bean.UserInfo;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ict.db.*;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpSession;

/**
 *
 * @author s1919
 */
@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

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
        
        if (!isAuthenticated(request) && !("authenticate".equals(action))) {
                doLogin(request, response);
                return;
        }
        
        if ("authenticate".equals(action)) {
              doAuthenticate(request, response);
              
        } else if ("logout".equals(action)) {
               doLogout(request, response);
        } else {
          response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED);
        }

    }
    
    private void doAuthenticate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("txt_uname");
        String password = request.getParameter("txt_password");
        
        String targetURL;
        
        boolean isValid;
        isValid = db.isValidUser(username, password);

        if(isValid){
            targetURL = checkRole(request, response, username, password); 
            request.setAttribute("errorMsg","");  
        }else {
            targetURL = "login.jsp";    //loginError
            request.setAttribute("errorMsg","Invalid username or password");
        }
        
        RequestDispatcher rd;
        rd = getServletContext().getRequestDispatcher("/"+ targetURL);
        rd.forward(request, response);
    }
    
    private boolean isAuthenticated(HttpServletRequest request){
        boolean result = false;
        
        HttpSession session = request.getSession();
        if(session.getAttribute("userInfo") != null){
            result= true;
        }
        
        return result;
    }
    
    private void doLogin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String targetURL = "login.jsp";
        
        RequestDispatcher rd;
        rd = getServletContext().getRequestDispatcher("/"+ targetURL);
        rd.forward(request, response);
    }
    
    private void doLogout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if(session != null){
            session.removeAttribute("userInfo");
            session.invalidate();
        }
        
        doLogin(request, response);
    }
    
    private String checkRole(HttpServletRequest request, HttpServletResponse response, String username, String password){
        
        UserInfo u1 = db.queryCustByUName(username);
        String role = u1.getRole();
        
        String targetURL = "";
        
        switch (role){
            case "member":
                targetURL = "welcome.jsp";
                break;
            case "staff":
                targetURL = "staffMain.jsp";
                break;
            case "senior":
                targetURL = "seniorMain.jsp";      //seniorMain.jsp
                break;
        }        
                
        HttpSession session = request.getSession(true);
        UserInfo bean = db.queryCustByUName(username);
        
        
//        bean.setUsername(username);
//        bean.setPassword(password);
//        bean.setRole(role);


        session.setAttribute("userInfo", bean);

        return targetURL;
    }



}
