<%-- 
    Document   : staff_listBooking
    Created on : 2023年4月29日, 下午2:56:06
    Author     : s1919
--%>
<%@page import="java.util.ArrayList, ict.bean.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/StaffBookingList.css">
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
        
        
        <title>Handle Booking Page</title>
        
        <style type="text/css">
            body{
                max-width: 100%;
                overflow-x: hidden;
            }
            
            .input-search {
                width: 100%;
                align-content: center;
                color: white; 
                text-align: center;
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
                <li><a href="staffMain.jsp">Home</a></li>
                <li><a href="ListAllAccount?action=staffAccount">Account List</a></li>
                <li><a href="LoginController?action=logout">LogOut</a></li>
            </ul>
        </div>
            
        <%
            ArrayList<Venuebooking> bookingRecord  = (ArrayList<Venuebooking>)request.getAttribute("bookingsForStaff");
            out.println("<div class='container'>");
            out.println("<h1>Booking List</h1>");
            out.print("<input type='text' id='myInput' onkeyup='myFunction()' class='input-search' placeholder='UserName or BookingID to Search...'>");
            out.println("<table border='1' id='myTable'>");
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
                
                out.println("<a class='aBtn' href=\"HandleBooking?action=getEditBookingByStaff&b_id=" + v.getBookingID() + "\">Handle</a>"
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
        <input style="top:60%;" onclick="location.href='staffMain.jsp'" class="backButton" type="button" value="Back">
        </div>
        
    </body>
</html>
