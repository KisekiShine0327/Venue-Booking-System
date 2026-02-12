<%-- 
    Document   : staff_addVenue
    Created on : 2023年5月10日, 下午4:21:52
    Author     : s1919
--%>

<%@page import="java.util.ArrayList, ict.bean.*" %>
<jsp:useBean id="vEdit" scope="request" class="ict.bean.VenueInfo" />
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/StaffEditVenue.css">
        <title>Venue Add Page</title>
        
        <style type="text/css">
            body{
                max-width: 100%;
                overflow-x: hidden;
            }
            
            form{
                margin-top:50px;
                /*margin-bottom:30px;*/
                height:60%;
                width:500px;
                /*max-width: 100%;*/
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
            
            String id = vEdit.getVenue_id() != null ? vEdit.getVenue_id(): "";
            
            String vName = "";
            String vType = "";
            String vCharge = "";
            String vDescription = "";
            String vLocation = "";
            int vCap = 0;
            int vFee = 0;
            int vNextYearFee = 0;
            String vImage = "";
            String vStatus = "";
            

            
            if(id != ""){
                vName = vEdit.getVenueName();
                vType = vEdit.getVType();
                vCharge = vEdit.getVCharge();
                vDescription = vEdit.getVenueDescription(); 
                vLocation = vEdit.getVenueLocation();
                vCap = vEdit.getVenueCapacity();
                vFee = vEdit.getVenuePrice();
                vNextYearFee = vEdit.getNextYearPrice();
                vImage = vEdit.getVenueImage();
                vStatus = vEdit.getStatus();
                
                
            }
  
            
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
            
        <form method="post" action="EditVenue">
            <h3>Venue Detail</h3>
            
            <input type="hidden" name="action" value="add" />
            <input type="hidden" name="status" value="<%= vStatus %>" />
            
            <input name="id" type="hidden" value="<%= id %>"/>
            <input name="typeOf" type="hidden" value="no"/>
            
            <label for="name">Name</label>
            <input name="name" type="text" value="<%= vName %>"/><br/>  
            
            <label for="charge">Person-in-Charge</label>
            <input name="charge" type="text" value="<%= vCharge %>"/><br/>
            
            <label for="description">Description</label>
            <textarea name="description" type="text" rows="4"><%= vDescription %></textarea><br/>
            
            <label for="location"> Location</label>
            <input name="location" list="loc" type="text" value="<%= vLocation %>"/><br/>
            <datalist id="loc">
                <option value="Tuen Mun">
                <option value="Sha Tin">
                <option value="Tsing Yi">
                <option value="Lee Wai Lee">
                <option value="Chai Wan">
            </datalist>
            
            
            
            <label for="capacity">Capacity</label>
            <input name="capacity" type="number" value="<%= vCap %>"/><br/>
            
            <label for="fee">Booking Fee</label>
            <input name="fee" type="number" value="<%= vFee %>"/><br/>
            
            <label for="nextYearFee">Next Year Fee</label>
            <input name="nextYearFee" type="number" value="<%= vNextYearFee %>"/><br/>
            
            <label for="img">Image</label>
            <input name="img" type="text" value="<%= vImage %>"/><br/>
            
           
            
            <td><input type="submit" value="submit"/><br/>
                
            
            
        </form>
            
        </div>
            <input style='left:40%;top:60%;' onclick="location.href='HandleVenue?action=list'" class="backButton" type="button" value="Back">
        </div>
           
    </body>
</html>

