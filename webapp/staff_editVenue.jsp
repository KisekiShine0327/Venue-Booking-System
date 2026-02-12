<%-- 
    Document   : staff_editVenue
    Created on : 2023年4月23日, 下午4:01:20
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
        <title>Venue Edit Page</title>
        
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
        <%! 
            public String getTime(int num1, String type1){
                String time1 = "";
                if(num1 == 8 || num1 == 9){
                    if(type1.equals("start")){
                        time1 = "0"+num1+":00";
                    }else{
                        time1 = "0"+num1+":59";
                    }
                }else{
                    if(type1.equals("start")){
                        time1 = num1+":00";
                    }else{
                        time1 = num1+":59";
                    }
                }
                return time1;
            }   
        
        %>        
        
        <%
            String actionType = vEdit.getVenue_id() != null ? "edit":"add"; 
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
            
            ArrayList<TimeslotBean> vTime = null;
            String ttb = "";
            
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
                
                vTime  = (ArrayList<TimeslotBean>)request.getAttribute("vTime");
                ttb = "<table border='1'><tr>"
                                    + "<th>Date</th>"
                                    + "<th>Start Time</th>"
                                    + "<th>End Time</th>"
                                    + "<th>Status</th>"
                                    + "<th>Disable</th>"
                                    + "<th>Delete</th>"
                                    + "</tr>";
                                    
                for(int i=0; i<vTime.size(); i++){
                    TimeslotBean v = vTime.get(i);

                    ttb += "<tr>"
                        +"<input type='hidden' id='tId"+ (i+1) +"' name='tId"+ (i+1) +"' value='"+ v.getTimeId() +"' readonly >"
                        + "<td>" + "<input id='tDate"+ (i+1) +"' name='tDate"+ (i+1) +"' type='text' value='"+  v.getDate() +"' readonly >" +"</td>"
                        + "<td>" + "<input id='tStart"+ (i+1) +"' name='tStart"+ (i+1) +"' type='text' value='"+ getTime(v.getStartTime(), "start") +"' readonly >" + "</td>"
                        + "<td>" + "<input id='tEnd"+ (i+1) +"' name='tEnd"+ (i+1) +"' type='text' value='"+ getTime(v.getEndTime(), "end")+"' readonly >" + "</td>"
                        + "<td>" + v.getStatus() + "</td>"
                        + "<td>" + "<a id='aBtn' href=\"EditVenue?action=changeStatusForTime&tid=" + v.getTimeId() + "&tStatus="+ v.getStatus() +"&vid="+ id +" \">Disable/Enable</a>" + "</td>"
                        + "<td>" + "<a id='aBtn' href=\"EditVenue?action=deleteForTime&tid=" + v.getTimeId() + "&vid="+ id +" \">Delete</a>" + "</td>"
                        + "</tr>";
                }
                ttb += "</table>";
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
        <form method="get" action="EditVenue">
            <h3>Venue Detail</h3>
            <input type="hidden" name="action" value="<%= actionType %>" />
            <input type="hidden" name="status" value="<%= vStatus %>" />
            
            <input name="id" type="hidden" value="<%= id %>"/>
            <input name="typeOf" type="hidden" value="<%= vType %>"/>
            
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
            
            <label for="timeslot">Timeslot</label> 
            <input name="timeslot" type="text" class="read" value="<%= vTime.size() %>" style="background-color:gray;" readonly/>   
            <% out.println("<a id='aBtn' href=\"EditVenue?action=getAddTimeslot&vid="+ id +" \">Add</a>"); %>
            <%  if(vTime.size() != 0){
                    out.println(ttb);
                }
             %>   
           
            
            <td><input type="submit" value="submit"/><br/>
                
            
            
        </form>
        </div>
             <input style='left:40%;top:60%;' onclick="location.href='HandleVenue?action=list'" class="backButton" type="button" value="Back">
        </div>
             
    </body>
</html>
