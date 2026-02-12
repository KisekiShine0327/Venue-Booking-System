<%-- 
    Document   : UI
    Created on : 2023年4月28日, 上午10:58:51
    Author     : user
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList, ict.bean.*" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/Mainpage.css">
        <title>Home Page</title>
        
    </head>
    <body>
        <%
                UserInfo u1 = (UserInfo)request.getSession(false).getAttribute("userInfo");
        %>
        <jsp:useBean id="userInfo" scope="session" class="ict.bean.UserInfo" />
        <div class="banner">
            <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="welcome.jsp">Home</a></li>
                    <li><a href="personalAccount.jsp">My Account</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
            
            <div class="content">
                <h1>Welcome <%=userInfo.getUsername()%></h1>
                <p>Easy Booking Venue Service</p>
                <div>
                    <button type="button" onclick="location.href='HandleBooking?action=list'"><span></span>Go To Booking</button>
                    <button type="button" onclick="location.href='guestManagement.jsp'"><span></span>View My Booking</button>
                    
<!--                    onclick="location.href='HandleBooking?action=list'"
                    onclick="location.href='guestManagement.jsp'"-->
                </div>
            </div>
        </div>
    </body>
</html>
