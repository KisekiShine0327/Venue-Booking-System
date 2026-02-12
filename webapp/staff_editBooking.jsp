<%-- 
    Document   : staff_editBooking
    Created on : 2023年4月29日, 下午4:26:14
    Author     : s1919
--%>
<%@page import="java.util.ArrayList, ict.bean.*" %>
<jsp:useBean id="bHandle_staff" scope="request" class="ict.bean.Venuebooking" />
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="/WEB-INF/tlds/checkStatus.tld" prefix="book" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        
        <link rel="stylesheet" href="css/StaffEditBooking.css">
        <link rel="preconnect" href="https://fonts.gstatic.com">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;600&display=swap" rel="stylesheet">
        
        <title>Handle Booking Page</title>
        
        <style type="text/css">
            body{
                max-width: 100%;
                overflow-x: hidden;
            }
            form{
                height:53%;
                max-width: 100%;
                overflow-x: hidden;
            }
            
            #aBtn{
                text-decoration: none;

                color: #f4e603;
                background:  #0066cc;
                cursor: pointer;
                text-align: center;
                border-radius: 2px;
                box-shadow: 0 0 0 2px rgba(0,0,0,.2), 0 3px 8px 0 rgba(0,0,0,.15);
                
            }
            

            #aBtn:not(:disabled):hover,
            #aBtn:not(:disabled):focus {
              outline: 0;
              color: #0066cc;
              background:  #f4e603;
              box-shadow: 0 0 0 2px rgba(0,0,0,.2), 0 3px 8px 0 rgba(0,0,0,.15);
            }

            #aBtn:disabled {
              filter: saturate(0.2) opacity(0.5);
              -webkit-filter: saturate(0.2) opacity(0.5);
              cursor: not-allowed;
            }
        </style>
        
        
    </head>
    <body>
        
        <%
//            String actionType = bHandle_staff.getBookingID() != null ? "edit":"add"; 
            String b_id = bHandle_staff.getBookingID() != null ? bHandle_staff.getBookingID(): "";
            
            String username = "";
            String fName = "";
            String lName = "";
            String phone = "";
            String email = "";
            String venue_id = "";
            String venueName = "";
                    
            int guestNo = 0;
            int cost = 0;
            String purpose = "";
            
            String bookStatus = "";
            String status = "";
            
            String bookingDate = "";
            int startTime = 0;
            int endTime = 0;
            
            String bookingCheckIn = "";
            String bookingCheckOut = "";
            String isCheck = "";
            
            if(b_id != ""){
                username = bHandle_staff.getUsername();
                fName = bHandle_staff.getFName();
                lName = bHandle_staff.getLName();
                phone = bHandle_staff.getBookingPhone(); 
                email = bHandle_staff.getBookingEmail();
                venue_id = bHandle_staff.getBookingVenueID();
                venueName = bHandle_staff.getBookingVenueName();
                guestNo = bHandle_staff.getBookingGuestNum();
                cost = bHandle_staff.getBookingCost();
                purpose = bHandle_staff.getBookingPurpose();
                bookStatus = bHandle_staff.getBookingStatus();
                status = bHandle_staff.getIsStatus();
                
                bookingDate = bHandle_staff.getBookingDate();
                startTime = bHandle_staff.getStartTime();
                endTime = bHandle_staff.getEndTime();
                
                bookingCheckIn = bHandle_staff.getBookingCheckIn();
                bookingCheckOut = bHandle_staff.getBookingCheckOut();
                isCheck = bHandle_staff.getIsCheck();
            }
            
            ArrayList<venueGuest> bHandle_guest  = (ArrayList<venueGuest>)request.getAttribute("bHandle_guest");
            String gtb = "<table border='1'><tr>"
                               + "<th>Guest Name</th>"
                               + "<th>Guest Email</th>"
                                + "<th>Status</th>"
                               + "<th>Option</th>"
                               + "<th>Delete</th>"
                               + "</tr>";
            for(int i=0; i<bHandle_guest.size(); i++){
                venueGuest v = bHandle_guest.get(i);

                gtb += "<tr>"
                    +"<input type='hidden' id='gId"+ (i+1) +"' name='gId"+ (i+1) +"' value='"+ v.getGuestID() +"' >"
                    + "<td>" + "<input id='gName"+ (i+1) +"' name='gName"+ (i+1) +"' type='text' value='"+v.getGuestName() +"' >" +"</td>"
                    + "<td>" + "<input id='gEmail"+ (i+1) +"' name='gEmail"+ (i+1) +"' type='text' value='"+v.getGuestEmail() +"' >" + "</td>"
                    + "<td>" + v.getStatus() + "</td>"
                    + "<td>" + "<a id='aBtn' href=\"HandleGuest?action=changeStatus&id=" + v.getGuestID() + "&status="+ v.getStatus() +"&role='staff'&bid="+ bHandle_staff.getBookingID() +" \">Disable/Enable</a>" + "</td>"
                    + "<td>" + "<a id='aBtn' href=\"HandleGuest?action=delete&id=" + v.getGuestID() + "&role='staff'&bid="+ bHandle_staff.getBookingID() +" \">Delete</a>" + "</td>";
                
//                if("confirmed".equalsIgnoreCase( bookStatus)){
                if("Y".equalsIgnoreCase(isCheck) && !"finished".equalsIgnoreCase(status)){
                    gtb += "<td>" + "<a id='aBtn' href=\"HandleGuest?action=checkForGuest&id=" + v.getGuestID() + "&role='staff'&bid="+ bHandle_staff.getBookingID() +" \">Check</a>" + "</td>";
                }
                gtb += "</tr>";
            }
            gtb += "</table>";
  
        %>
        
        
        <div class="banner">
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
                <form method="post" action="EditBooking">
                    <h3>Booking Detail</h3>
                    <input type="hidden" name="status" value="<%= status %>" />
                    <input type="hidden" name="action" value="editByStaff" />

                    <p style="color:red">				   		
                        <%
                            if(request.getAttribute("errorMsgForStaffEdit")!=null){
                                out.println(request.getAttribute("errorMsgForStaffEdit"));   
                            }
                        %>
                    </p> 

                    <label for="b_id">Booking ID</label>
                        <input name="b_id" type="text" class="read" value="<%= b_id %>" style="background-color:gray;" readonly/>

                    <label for="venue_id">Venue ID</label> 
                        <input name="venue_id" type="text" class="read" value="<%= venue_id %>" style="background-color:gray;" readonly/>   

                    <label for="venueName">Venue Name</label>
                        <input name="venueName" type="text" class="read" value="<%= venueName %>" style="background-color:gray;" readonly/>   


                    <label for="cost">Cost</label> 
                        <input name="cost" type="text" class="read" value="<%= cost %>" style="background-color:gray;" readonly/>   



                    <label for="username">Username</label>
                    <input name="username" type="text" class="read" value="<%= username %>" style="background-color:gray;" readonly/>   

                    <label for="fName">First Name</label>
                    <input name="fName" type="text" value="<%= fName %>"/>   

                    <label for="lName">Last Name</label>
                    <input name="lName" type="text" value="<%= lName %>"/>   


                    <label for="phone">Phone</label> 
                    <input name="phone" type="text" value="<%= phone %>"/>   

                    <label for="email">Email</label> 
                    <input name="email" type="text" value="<%= email %>"/>   


                    <label for="purpose">Purpose</label>
                    <input name="purpose" type="text" list="pur" value="<%= purpose %>"/> 
                    <datalist id="pur">
                        <option value="Marriage">
                        <option value="Party">
                        <option value="Company Activities">
                        <option value="Event">
                    </datalist>

                    <label for="guestNo">Guest Number</label> 
                    <input name="guestNo" type="text" class="read" value="<%= bHandle_guest.size() %>" style="background-color:gray;" readonly/>   
                    <input name="guestNo2" type="hidden"  value="<%= guestNo %>" />
                    <% out.println("<a id='aBtn' href=\"HandleBooking?action=getAddGuest&bid=" + b_id + "&role=staff&vid="+ venue_id +" \">Add</a>"); %>
                    <% out.println(gtb);%>

                    <label for="bookingDate">Booking Date</label>
                    <input name="bookingDate" type="text" class="read" value="<%= bookingDate %>" style="background-color:gray;" readonly/>   

                    <label for="startTime">Start Time</label>
                    <input name="startTime" type="text" class="read" value="<%= startTime  %>" style="background-color:gray;" readonly/>   

                    <label for="endTime">End Time</label> 
                    <input name="endTime" type="text" class="read" value="<%= endTime  %>" style="background-color:gray;" readonly/>   


                    <label for="bookingCheckIn">Check-In</label>
                    <input name="bookingCheckIn" type="text" class="read" value="<%= bookingCheckIn %>" style="background-color:gray;" readonly/>   

                    <label for="bookingCheckOut">Check-Out</label>
                    <input name="bookingCheckOut" type="text" class="read" value="<%= bookingCheckOut %>" style="background-color:gray;" readonly/>   


                    <label for="isCheck">isCheck</label>
                    <input name="isCheck" type="text" class="read" value="<%= isCheck %>" style="background-color:gray;" readonly/>   


                    <label for="bookStatus">Request Status</label> 
                    <input name="bookStatus" type="text" class="read" value="<%= bookStatus %>" style="background-color:gray;" readonly/>   


                    <label for="status">Status</label>
                    <input name="status" type="text" class="read" value="<%= status %>" style="background-color:gray;" readonly/>   


                    <div>
                    <% 
                        out.println("<a id='aBtn' href=\"HandleBooking?action=changeStatus&id=" + b_id + "&status="+ status +"\">Disable/Enable</a>");
                        out.println("<a id='aBtn' href=\"HandleBooking?action=delete&id=" + b_id + " \">Delete</a>");
                        
//                        out.println("<a id='aBtn' href=\"HandleBooking?action=confirmRequest&id=" + b_id + "&bookStatus="+ bookStatus  +" \">Confirm Request</a>");
//                        
//                        out.println("<a id='aBtn' href=\"HandleBooking?action=checkIn&id=" + b_id + "\">Check-In</a>");
//                        out.println("<a id='aBtn' href=\"HandleBooking?action=checkOut&id=" + b_id + "\">Check-Out</a>");

                    %>
                    
                    <book:checkStatusHandler bookID="<%= b_id %>" bookStatus="<%= bookStatus %>" />


                    </div>
                    <input type="submit" class="backButton" value="Edit">
                    <input onclick="location.href='HandleBooking?action=staff_list'" class="backButton" type="button" value="Back">
                </form>
            </div>
        </div>
    </body>
</html>
