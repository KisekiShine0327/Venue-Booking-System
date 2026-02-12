<%-- 
    Document   : editBooking
    Created on : 2023年5月4日, 下午2:52:58
    Author     : s1919
--%>

<%@page import="java.util.ArrayList, ict.bean.*" %>
<jsp:useBean id="bHandle_member" scope="request" class="ict.bean.Venuebooking" />
<jsp:useBean id="userInfo" scope="session" class="ict.bean.UserInfo" />
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        
        <link rel="stylesheet" href="css/StaffEditBooking.css">
        <link rel="preconnect" href="https://fonts.gstatic.com">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;600&display=swap" rel="stylesheet">
        
        <title>Booking Edit Page</title>
        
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
//            String actionType = bHandle_member.getBookingID() != null ? "edit":"add"; 
            UserInfo u1 = (UserInfo)request.getSession(false).getAttribute("userInfo");
            
            String b_id = bHandle_member.getBookingID() != null ? bHandle_member.getBookingID(): "";
            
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
                username = bHandle_member.getUsername();
                fName = bHandle_member.getFName();
                lName = bHandle_member.getLName();
                phone = bHandle_member.getBookingPhone(); 
                email = bHandle_member.getBookingEmail();
                venue_id = bHandle_member.getBookingVenueID();
                venueName = bHandle_member.getBookingVenueName();
                guestNo = bHandle_member.getBookingGuestNum();
                cost = bHandle_member.getBookingCost();
                purpose = bHandle_member.getBookingPurpose();
                bookStatus = bHandle_member.getBookingStatus();
                status = bHandle_member.getIsStatus();
                
                bookingDate = bHandle_member.getBookingDate();
                startTime = bHandle_member.getStartTime();
                endTime = bHandle_member.getEndTime();
                
                bookingCheckIn = bHandle_member.getBookingCheckIn();
                bookingCheckOut = bHandle_member.getBookingCheckOut();
                isCheck = bHandle_member.getIsCheck();
            }
            
            ArrayList<venueGuest> bHandle_mGuest  = (ArrayList<venueGuest>)request.getAttribute("bHandle_mGuest");
            String gtb = "<table border='1'><tr>"
                               + "<th>Guest Name</th>"
                               + "<th>Guest Email</th>"
                                + "<th>Status</th>"
                               + "<th>Delete</th>"
                               + "</tr>";
            for(int i=0; i<bHandle_mGuest.size(); i++){
                venueGuest v = bHandle_mGuest.get(i);

                gtb += "<tr>"
                    +"<input type='hidden' id='gId"+ (i+1) +"' name='gId"+ (i+1) +"' value='"+ v.getGuestID() +"' >"
                    + "<td>" + "<input id='gName"+ (i+1) +"' name='gName"+ (i+1) +"' type='text' value='"+v.getGuestName() +"' >" +"</td>"
                    + "<td>" + "<input id='gEmail"+ (i+1) +"' name='gEmail"+ (i+1) +"' type='text' value='"+v.getGuestEmail() +"' >" + "</td>"
                    + "<td>" + v.getStatus() + "</td>"
                    + "<td>" + "<a id='aBtn' href=\"HandleGuest?action=deleteByMember&id=" + v.getGuestID() + "&role='staff'&bid="+ bHandle_member.getBookingID() +" \">Delete</a>" + "</td>"
                    + "</tr>";
            }
            gtb += "</table>";
  
        %>

        <div class="banner">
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
            <form method="post" action="EditBooking">
                <h3>Booking Detail</h3>
                <input type="hidden" name="status" value="<%= status %>" />
                <input type="hidden" name="action" value="edit" />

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
                        <input name="guestNo" type="text" class="read" value="<%= bHandle_mGuest.size() %>" style="background-color:gray;" readonly/>   
                        <input name="guestNo2" type="hidden"  value="<%= guestNo %>" />
                        
                        <% out.println("<a id='aBtn' href=\"HandleBooking?action=getAddGuestByMember&bid=" + b_id + "&role=member&vid="+ venue_id +" \">Add</a>"); %>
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
                        if(bookStatus.equals("Waiting for payment")){
                            out.println("<a id='aBtn' href=\"HandleBooking?action=toPayment&bid=" + b_id + "&cost=" + cost + "\">Handle Payment</a>"); //new
                        }
                    %>



                    </div>
                        <input type="submit" class="backButton" value="Edit">
                        
                        <input onclick="location.href='HandleBooking?action=member_listRecord&uname=<%= userInfo.getUsername() %>'" class="backButton" type="button" value="Back">
                </form>
            </div>
        </div>
            
    </body>
</html>
