<%-- 
    Document   : bookingRecord
    Created on : 2023年5月4日, 下午2:40:44
    Author     : s1919
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList, ict.bean.*" %>
<jsp:useBean id="userInfo" scope="session" class="ict.bean.UserInfo" />


        
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/booking.css">   <!--change-->
        
<script>
		
    function myFunction(){
        var input, filter, table, tr, td, i, txtValue,txtValue2, td1;
        input = document.getElementById("myInput");
        filter = input.value.toUpperCase();
        table = document.getElementById("myTable");
        tr = table.getElementsByTagName("tr");

        for (i = 0; i < tr.length; i++) {
        td = tr[i].getElementsByTagName("td")[0];
        td1 = tr[i].getElementsByTagName("td")[1];

        if ((td)||(td1)) {
          txtValue = td.textContent || td.innerText;
          txtValue2 = td1.textContent || td1.innerText;
          if (txtValue.toUpperCase().indexOf(filter) > -1) {
            tr[i].style.display = "";
          }else if (txtValue2.toUpperCase().indexOf(filter) > -1) {
            tr[i].style.display = "";
          } else {
            tr[i].style.display = "none";
          }
        }       
      }
    }
			
</script>
        <title>Booking Record Page</title>
        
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
//            UserInfo u1 = (UserInfo)request.getSession(false).getAttribute("userInfo");
            ArrayList<Venuebooking> bookingRecord  = (ArrayList<Venuebooking>)request.getAttribute("bookingsForMember");
            out.println("<div class='container'>");
            out.println("<h1>Booking List</h1>");
            out.print("<input type='text' id='myInput' onkeyup='myFunction()' class='input-search' placeholder='UserName or BookingID to Search...'>");
            out.println("<table border='1'>");
            out.println("<thead>");
            out.println("<tr>");
            out.println("<th>BookingID</th> "
                    + "<th>UserName</th>"
                    + "<th>VenueID</th>"
                    + "<th>VenueName</th>"
                    + "<th>GuestNo.</th>"
                    + "<th>Cost</th>"
                    + "<th>Purpose</th>"
                    + "<th>Date</th>"   
                    + "<th>StartTime</th>"
                    + "<th>EndTime</th>"
                    + "<th>Booking Status</th>"
//                    + "<th>Check-In</th>"   
//                    + "<th>Check-out</th>"
                    + "<th>isCheck</th>"
                    + "<th>Status</th>"   
                    + "<th>Handle</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.print("<tbody>");
            for (int i = 0; i < bookingRecord.size(); i++) {
                Venuebooking v = bookingRecord.get(i);
                
                out.println("<tr>");

                out.println("<td>" + v.getBookingID() + "</td>");
                out.println("<td>" + v.getUsername() + "</td>");
                out.println("<td>" + v.getBookingVenueID() + "</td>");
                out.println("<td>" + v.getBookingVenueName() + "</td>");
                out.println("<td>" + v.getBookingGuestNum() + "</td>");
                out.println("<td>" + v.getBookingCost() + "</td>");
                out.println("<td>" + v.getBookingPurpose() + "</td>");     
                out.println("<td>" + v.getBookingDate() + "</td>");
                out.println("<td>" + v.getStartTime() + "</td>");
                out.println("<td>" + v.getEndTime() + "</td>");
                out.println("<td>" + v.getBookingStatus() + "</td>");
//                out.println("<td>" + v.getBookingCheckIn() + "</td>");
//                out.println("<td>" + v.getBookingCheckOut() + "</td>");
                out.println("<td>" + v.getIsCheck() + "</td>");
                out.println("<td>" + v.getIsStatus() + "</td>");
                out.println("<td>"); 
                
                out.println("<a class='aBtn' href=\"HandleBooking?action=getEditBookingByMember&b_id=" + v.getBookingID() + "\">Handle</a>"
                + "</td>");
                
                out.println("</tr>");

            }
            out.print("</tbody>");
            out.println("</table>");
            out.println("</br>");
        %>
        
        <%
            out.println("</div>");
        %>s
        <input style="top:60%;" onclick="location.href='welcome.jsp'" class="backButton" type="button" value="Back">
        </div>
            
    </body>
</html>
