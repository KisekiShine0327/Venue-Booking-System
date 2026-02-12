<%-- 
    Document   : staff_venue
    Created on : 2023年4月23日, 下午2:58:03
    Author     : s1919
--%>
<%@page import="java.util.ArrayList, ict.bean.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/StaffListVenue.css">
        <title>Venue Page</title>
        <style type="text/css">
            body{
                max-width: 100%;
                overflow-x: hidden;
            }
            .container{
                margin:40px;
            }
            
            table{
                
                height:70%;
                margin:20px;
            }
            
            .container{
                top: 50%;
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
                <a href="staffMain.jsp"><img src="img/logo.png" class="logo"></a>
                <ul>
                    <li><a href="staffMain.jsp">Home</a></li>
                    <li><a href="ListAllAccount?action=staffAccount">Account List</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
         </div>

        <%
            ArrayList<VenueInfo> staff_venues  = (ArrayList<VenueInfo>)request.getAttribute("staff_venues");
            
            out.println("<div class='container'>");
            out.println("<h1>Venue List</h1>");
     
            out.println("<table border='1'>");
             out.println("<thead>");
            out.println("<tr>");
            out.println("<th>Venue ID</th> "
                    + "<th>Name</th>"
                    + "<th>Person-in-Charge</th>"
                    + "<th>Description</th>"
                    + "<th>Location</th>"
                    + "<th>Capacity</th>"
                    + "<th>Booking Fee</th>"
                    + "<th>Image</th>"
                    + "<th>Status</th>"
                    + "<th>Option</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.print("<tbody>");
            for (int i = 0; i < staff_venues.size(); i++) {
                VenueInfo v = staff_venues.get(i);
                
                
                
                out.println("<tr>");

                out.println("<td>" + v.getVenue_id() + "</td>");
                out.println("<td>" + v.getVenueName() + "</td>");
                out.println("<td>" + v.getVCharge() + "</td>");
                
                out.println("<td>" + v.getVenueDescription() + "</td>");
                out.println("<td>" + v.getVenueLocation() + "</td>");
                out.println("<td>" + v.getVenueCapacity() + "</td>");
                out.println("<td>" + v.getVenuePrice() + "</td>");
                
                out.println("<td><img src='" + v.getVenueImage() + "' style='width:70px; height:70px'/></td>");
                out.println("<td>" + v.getStatus() + "</td>");
                
                
                out.println("<td>"); 
                out.println("<a class='aBtn' href=\"HandleVenue?action=changeStatus&id=" + v.getVenue_id() + "&status="+ v.getStatus() +"\">Disable/Enable</a><br/>");
                out.println("<a class='aBtn' href=\"HandleVenue?action=delete&id=" + v.getVenue_id() + "\">Delete</a><br/>");
                out.println("<a class='aBtn' href=\"HandleVenue?action=getEditVenue&id=" + v.getVenue_id() + "\">Edit</a>"
                + "</td>");
                
                out.println("</tr>");

            }
            out.print("</tbody>");
            out.println("</table>");
            out.println("</br>");
            %>
            
            <%
            out.println("</div>");
        %>
        <input  style="top:60%;" onclick="location.href='staff_addVenue.jsp'" class="backButton" type="button" value="Add Venue">
        <input  style="top:60%;" onclick="location.href='staffMain.jsp'" class="backButton" type="button" value="Back">
            
        
        </div>
    </body>
</html>
