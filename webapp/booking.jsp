<%-- 
    Document   : booking
    Created on : 2023年4月21日, 下午11:12:04
    Author     : user
--%>
<%@page import="java.util.ArrayList, ict.bean.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/booking.css">
        <title>Booking Page</title>
        
        <style type="text/css">
            body{
                max-width: 100%;
                overflow-x: hidden;
            }
            .container{
                margin:10px;
            }
            
            table {
                margin:5px;
                width: 1000px;
                border-collapse: collapse;
                overflow: hidden;
                box-shadow: 0 0 20px rgba(0,0,0,0.1);
            }
            
            .aBtn{
                text-decoration: none;

                color: #f4e603;
                background:  #0066cc;
                cursor: pointer;
                text-align: center;
                border-radius: 2px;
                box-shadow: 0 0 0 2px rgba(0,0,0,.2), 0 3px 8px 0 rgba(0,0,0,.15);
                
                
            }
            

            .aBtn:not(:disabled):hover,
            .aBtn:not(:disabled):focus {
              outline: 0;
              color: #0066cc;
              background:  #f4e603;
              box-shadow: 0 0 0 2px rgba(0,0,0,.2), 0 3px 8px 0 rgba(0,0,0,.15);
            }

            .aBtn:disabled {
              filter: saturate(0.2) opacity(0.5);
              -webkit-filter: saturate(0.2) opacity(0.5);
              cursor: not-allowed;
            }
            
            .container{
                height:60%;
                overflow-y: auto;
                overflow-x: hidden;
            }
        </style>
    </head>
    
    <body>       
       <div class="banner">
        <div class="navbar">
            <img src="img/logo.png" class="logo">
            <ul>
                <li><a href="welcome.jsp">Home</a></li>
                <li><a href="personalAccount.jsp">My Account</a></li>
                <li><a href="LoginController?action=logout">LogOut</a></li>
            </ul>
        </div>
           
       <%
            ArrayList<VenueInfo> venues  = (ArrayList<VenueInfo>)request.getAttribute("venues");
            out.println("<div class='container'>");
            out.println("<h1>Booking</h1>");
            out.println("<table border='1'>");
            out.println("<thead>");
            out.println("<tr>");
            out.println("<th>Venue ID</th>"
                    + "<th>Name</th>"
//                    + "<th>Type</th>"
                    + "<th>Person-in-Charge</th>"
                    + "<th>Description</th>"
                    + "<th>Location</th>"
                    + "<th>Capacity</th>"
                    + "<th>Booking Fee</th>"
                    + "<th>Image</th>"
                    + "<th>Booking</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.print("<tbody>");
            for (int i = 0; i < venues.size(); i++) {
                VenueInfo v = venues.get(i);
                out.println("<tr>");

                out.println("<td>" + v.getVenue_id() + "</td>");
                out.println("<td>" + v.getVenueName() + "</td>");
//                out.println("<td>" + v.getVType() + "</td>");
                out.println("<td>" + v.getVCharge() + "</td>");
                
                out.println("<td>" + v.getVenueDescription() + "</td>");
                out.println("<td>" + v.getVenueLocation() + "</td>");
                out.println("<td>" + v.getVenueCapacity() + "</td>");
                out.println("<td>" + v.getVenuePrice() + "</td>");
                out.println("<td><img src='" + v.getVenueImage() + "' style='width:100px; height:100px'/></td>");
                
                
//                out.println("<td><a href=\"handleCustomer?action=delete&id=" + v.getVenue_id() + "\">delete</a></td>");
                out.println("<td><a class='aBtn' href=\"HandleBooking?action=getAddBooking&id=" + v.getVenue_id() + "\">Booking</a></td>");
                out.println("</tr>");

            }
            out.print("</tbody>");
            out.println("</table>");
            out.println("</br>");
            %>
            
            <%
            out.println("</div>");

        %>
        <input style="top:60%;" onclick="location.href='welcome.jsp'" class="backButton" type="button" value="Back">
       </div>
    </body>
</html>
