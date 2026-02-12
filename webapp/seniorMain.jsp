<%-- 
    Document   : seniorMain
    Created on : 2023年4月24日, 下午3:18:10
    Author     : s1919
--%>

<%@page import="ict.bean.UserInfo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/SeniorMain.css">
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
                    <li><a href="seniorMain.jsp">Home</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
            <div class="content">
                <h1>Welcome <%=userInfo.getUsername()%></h1>
                <div>
                    <button type="button" onclick="location.href='ListAllAccount?action=adminAccount'"><span></span>Account List</button>
                    <button type="button" onclick="location.href='HandleReport'"><span></span>Venue Report</button>
                    <button type="button" onclick="location.href='HandlePurposeReport'"><span></span>Purpose Report</button>
                    <button type="button" onclick="location.href='HandleAttendanceReport'"><span></span>Attendance Report</button>
                </div>
                    
            <!--        <input onclick="location.href='LoginController?action=logout'" type="button" value="LogOut">-->
            </div>
        </div>
    </body>
</html>
