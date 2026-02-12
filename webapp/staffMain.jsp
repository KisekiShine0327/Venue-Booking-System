<%-- 
    Document   : staffMain
    Created on : 2023年4月22日, 下午2:00:05
    Author     : s1919
--%>
<%@page import="ict.bean.UserInfo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/StaffMain.css">
        <title>Staff Home Page</title>
    </head>
    
         <%
                UserInfo u1 = (UserInfo)request.getSession(false).getAttribute("userInfo");
        %>
        <jsp:useBean id="userInfo" scope="session" class="ict.bean.UserInfo" />
        <div class="banner">
            <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="staffMain.jsp">Home</a></li>
                    <li><a href="ListAllAccount?action=staffAccount">Account List</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
            <div class="content">
                <h1>Welcome <%=userInfo.getUsername()%></h1>
                <div>
                    <button type="button" onclick="location.href='HandleVenue?action=list'"><span></span>Handle Venue</button>
                    <button type="button" onclick="location.href='HandleBooking?action=staff_list'"><span></span>Handle Booking</button>
                </div>
            </div>
        </div>
    
</html>
