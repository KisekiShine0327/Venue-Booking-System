<%-- 
    Document   : editGuset
    Created on : 2023年5月4日, 下午4:00:39
    Author     : s1919
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList, ict.bean.*, ict.db.*" %>
<jsp:useBean id="bHandle_staff" scope="request" class="ict.bean.Venuebooking" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/member_editGuest.css">
        <title>Edit Guset Page</title>
    </head>
    <body>
               <div class="banner">
        <%
//            ArrayList<venueGuest> guestList  = (ArrayList<venueGuest>)request.getAttribute("bGuestEdit");
            String b_id = (String)request.getAttribute("bid_addGuest");
            String role1 = (String)request.getAttribute("role_addGuest");
            String vid = (String)request.getAttribute("vid_addGuest");
            

            out.println("<h1 style='width:50%'>Add Guest</h1>");
            
        %>
            <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                     <li><a href="welcome.jsp">Home</a></li>
                    <li><a href="personalAccount.jsp">My Account</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
            <div class="background">
            <div class="shape"></div>
            <div class="shape"></div>
            </div>

        <div class="content">
                <br/>
                <br/>
                <form method="post" action="HandleGuest">
                    <input type="hidden" name="action" id="action" value="addByMember">
                    <input type="hidden" name="role" id="role" value="<%= role1 %>">
                    <input type="hidden" name="vid" id="vid" value="<%= vid %>">
                    <input type="hidden" name="bid" value="<%= b_id %>">
                    <h3>Edit Guest</h3>

                  <label for="b_id">Booking ID</label> 
                  <input name="b_id" id="b_id" type="text" value="<%= b_id %>" style="background-color:gray;" readonly="true" />  
                 <br>
                  <label for="gName">Guest Name</label>
                  <input name="gName" id="gName" type="text" required="true" />  
                  <br>

                  <label for="gEmail">Guest Email</label> 
                  <input name="gEmail" id="gEmail" type="text" required="true" />  
                  <br>
                  <input type="submit" value="Submit">
                        <br>
                        <input onclick="location.href='HandleBooking?action=getEditBookingByMember&b_id=<%= b_id %>'" class="backButton" type="button" value="Back">
                </form>
            </div>
        </div> 
    </body>
    
</html>
