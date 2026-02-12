<%-- 
    Document   : staff_editGuestForBook
    Created on : 2023年4月29日, 下午7:56:28
    Author     : s1919
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/staff_editGuestForBook.css">
        <title>Edit Guests Page</title>
        
    </head>
    <body>
        <%@page import="java.util.ArrayList, ict.bean.*, ict.db.*" %>
        
        <jsp:useBean id="bHandle_staff" scope="request" class="ict.bean.Venuebooking" />
        
       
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
                    <li><a href="staffMain.jsp">Home</a></li>
                    <li><a href="ListAllAccount?action=staffAccount">Account List</a></li>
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
                    <input type="hidden" name="action" id="action" value="add">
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
                        <input onclick="location.href='HandleBooking?action=getEditBookingByStaff&b_id=<%= b_id %>'" class="backButton" type="button" value="Back">
                </form>
            </div>
        </div>

    </body>
</html>
