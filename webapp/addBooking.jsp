<%-- 
    Document   : addBooking
    Created on : 2023年4月24日, 下午4:27:08
    Author     : s1919
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page import="java.util.*, ict.bean.*" %>
<jsp:useBean id="addBookVenue" scope="request" class="ict.bean.VenueInfo" />
<jsp:useBean id="addBookTimeslist" scope="request" class="java.util.ArrayList<ict.bean.TimeslotBean>" />

        <%
//            String actionType = addBookVenue.getVenue_id() != null ? "edit":"add"; 
            String v_id = addBookVenue.getVenue_id() != null ? addBookVenue.getVenue_id(): "";
            
            String vName = "";
            String vType = "";
            String vCharge = "";
            String vDescription = "";
            String vLocation = "";
            int vCap = 0;
            int vFee = 0;
            String vImage = "";  
            
            if(v_id != ""){
                vName = addBookVenue.getVenueName();
                vType = addBookVenue.getVType();
                vCharge = addBookVenue.getVCharge();
                vDescription = addBookVenue.getVenueDescription(); 
                vLocation = addBookVenue.getVenueLocation();
                vCap = addBookVenue.getVenueCapacity();
                vFee = addBookVenue.getVenuePrice();
                vImage = addBookVenue.getVenueImage();
            }
            
            UserInfo userInfo = (UserInfo)session.getAttribute("userInfo");
            
            String username = userInfo.getUsername();
            String firstName = "";
            String lastName = "";
            String bookingPhone = "";
            String bookingEmail = "";
            
            if(username != ""){
                firstName = userInfo.getFirstName();
                lastName = userInfo.getLastName();
                bookingPhone = userInfo.getPhoneNum();
                bookingEmail = userInfo.getEmail(); 
            }
            
            int timeslotCount = 0;
            for(int i = 0; i<addBookTimeslist.size(); i++){
                
                out.println("<input type='hidden' name='timeslotDate"+ i +"' id='timeslotDate"+ i +"' value='"+ addBookTimeslist.get(i).getDate() +"' class='timeslotDate'>");
                out.println("<input type='hidden' name='timeslotStartTime"+ i +"' id='timeslotStartTime"+ i +"' value='"+ addBookTimeslist.get(i).getStartTime() +"' class='timeslotStartTime' >");
                out.println("<input type='hidden' name='timeslotEndTime"+  i +"' id='timeslotEndTime"+  i +"' value='"+  addBookTimeslist.get(i).getEndTime() +"' class='timeslotEndTime' >");
                timeslotCount = addBookTimeslist.size();
            }   
            out.println("<input type='hidden' name='timeslotCount' id='timeslotCount' value='"+ timeslotCount +"'>");
            
            
            

%>

        
        
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/bookingpage.css">
        <title>Add Booking Page</title>
        
        <!--<script type="text/javascript" src="jslib/jquery-ui.js"></script>-->

        <script type="text/javascript" 
            src="jslib/jquery-1.11.1.js">
        </script>
        
        <script>
            var today = new Date();
            var dd = today.getDate();
            var mm = today.getMonth() + 1; 
            var yyyy = today.getFullYear();

            if (dd < 10) {
               dd = '0' + dd;
            }

            if (mm < 10) {
               mm = '0' + mm;
            } 

            today = yyyy + '-' + mm + '-' + dd;
//            document.getElementById("bookDate").setAttribute("min", today);
            

            
            
        </script>
        
        <script type="text/javascript"> 
            $(document).ready(function(){
                
                var fee_val = 0;
                var DateList=[];
                var timeslotCount = $("#timeslotCount").val();
                
                for(var x1=0; x1<timeslotCount; x1++){
                    DateList.push({
                        date: $("#timeslotDate" + x1).val(),
                        startTime: $("#timeslotStartTime" + x1).val(),
                        endTime: $("#timeslotEndTime" + x1).val()
                    });
                }  
                
                $("#bookDate").click(function(){
                    $(this).attr('min', today);
                });
                
                setValue();  
//                $("#c_fName").val($("#fName").val());
//                $("#c_lName").val($("#lName")val());
                $("#fName").change(function(){
                    $("#c_fName").val($(this).val());
                });
                $("#lName").change(function(){
                    $("#c_lName").val($(this).val());
                });
                $("#lName").change(function(){
                    $("#c_lName").val($(this).val());
                });
                $("#phone").change(function(){
                    $("#c_phone").val($(this).val());
                });
                $("#email").change(function(){
                    $("#c_email").val($(this).val());
                });
                $("#bookPurpose").change(function(){
                    $("#c_purpose").val($(this).val());
                });

                $("#bookDate").change(function(){ 
                    $("#startTime").val("");
                    $("#endTime").val("");
                    
                    $("#st_hidden").val("");
                    $("#et_hidden").val("");
                    
                    fee_val = 0
                    $("#fee1").val("");
                    $("#c_fee1").val("");
                    
                    $("#time_title").html($(this).val());
                    
                    $("#c_bookDate").val($(this).val());
                    $("#c_startTime").val("");
                    $("#c_endTime").val("");
                    
                    $(".timeTable_tr").css("background-color", "yellow");    
                });
                

                
                
                $("#dateTimeBtn").click(function(){ 
                    if($("#bookDate").val() == ""){
                        window.alert("please select a date!");
                    }else{
                        $("#id01").css("display", "block");
//                        alert(DateList[0].date);
//                        alert($("#bookDate").val());     
                        for(var i2=0; i2<DateList.length; i2++){
                            if(DateList[i2].date ==  $("#bookDate").val()){
//                                $("#timeTable_"+ DateList[i2].startTime).css("background-color", "red");
//                                $("#timeTable_"+ DateList[i2].endTime).css("background-color", "red");
                                
                                for(var x2=DateList[i2].startTime; x2<=DateList[i2].endTime; x2++){
                                        $("#timeTable_"+ x2).css("background-color", "red");
                                }
                                
                            }
                        }
                    }     
                });
                
                var isSeleted = false;
                $("#confirmBtn").click(function(){
                    var st2 = parseInt($("#startTime_2").val());
                    var et2 = parseInt($("#endTime_2").val());
                    
                    
                    for(var i2=0; i2<DateList.length; i2++){
                            if(DateList[i2].date == $("#bookDate").val()){
                                for(var x2=st2; x2<=et2; x2++){
                                    for(var x3=DateList[i2].startTime; x3<=DateList[i2].endTime; x3++){
                                        if(x3 == x2){
                                            isSeleted = true;
                                        }
                                    }
                                }
                            }
                    }

                    if(st2 > et2){
                        alert("End time cannot be earlier than start time");
                    }else if(isSeleted == true){
                        alert("These times cannot be selected.");
                        
                    }else{
                        $("#startTime").val(getTime(st2, 'start'));
                        $("#endTime").val(getTime(et2, 'end')); 
                        
                        $("#st_hidden").val(st2);
                        $("#et_hidden").val(et2);

                        
                        $("#c_startTime").val($("#startTime").val());
                        $("#c_endTime").val($("#endTime").val());
                        
                        fee_val = (1 + parseInt($("#et_hidden").val()) - parseInt($("#st_hidden").val())) * parseInt($("#fee").val()) ;
                        $("#fee1").val(fee_val);
                        $("#c_fee1").val(fee_val);
                        
                        $('#id01').css('display', 'none');  
                    }
                    
                    isSeleted = false;
                    
                });
                
                function getTime(num1, type1) {
                    var time1;
                    if(num1 == 8 || num1 == 9 ){
                        if(type1 == 'start'){
                            time1 = '0'+num1+':00';
                        }else{
                            time1 = '0'+num1+':59';
                        }
                    }else{
                        if(type1 == 'start'){
                            time1 = num1+':00';
                        }else{
                            time1 = num1+':59';
                        }
                    }
                    return time1;
                }
                
                $("#guestNo").change(function(){
                    $("#ga").val("");
                    
                    
                    var gt1 = "<tr><th>Guest Name</th><th>Guest Email</th></tr>";
                    for(var i=1; i<=$("#guestNo").val(); i++){
                        gt1 += " <tr><td>"+ "<input type='text' name='guestName"+i+"' id='guestName"+i+"'   >" +"</td>\n\
                            <td>"+ "<input type='text' name='guestEmail"+i+"' id='guestEmail"+i+"'   >" +"</td></tr>";
                    }
                    $("#guestTable").html(gt1);
                    
                    $("#c_guestNo").val($(this).val()); 
                });
                
                $(".addGuestBtn").click(function(){
                    if($("#guestNo").val() == ""){
                        window.alert("please enter the guest number!");
                    }else{
                        $("#id02").css("display", "block");
                    }
                    
                });
                
                var isEntered = false;
                
                $("#confirmBtn_2").click(function(){
                    for(var i2=1; i2<=$("#guestNo").val(); i2++){
                        if($("#guestName"+i2).val()=="" || $("#guestEmail"+i2).val()==""){
                            isEntered = true;
                        }
                    }
                    if(isEntered == true){
                        alert("no");
                    }else{
                        $("#ga").val("Added");

                        
                        $('#id02').css('display', 'none');  
                    }
                    isEntered = false;
                });
                    
                function setValue(){
                    $("#c_fName").val($("#fName").val());
                    $("#c_lName").val($("#lName").val());
                    $("#c_phone").val($("#phone").val());
                    $("#c_email").val($("#email").val());
                    $("#c_purpose").val($("#bookPurpose").val());
                    
                    $("#c_bookDate").val($("#bookDate").val());
                    $("#c_startTime").val($("#startTime").val());
                    $("#c_endTime").val($("#endTime").val());
                    $("#c_fee1").val($("#fee1").val());
                    
                    $("#c_guestNo").val($("#guestNo").val()); 
                    
                } 
                
            });
            
        </script>
        

        
        <style>
            * {
              box-sizing: border-box;
            }

            body {
              background-color: #f1f1f1;
            }

            #bookForm {
              background-color: #ffffff;
                position: absolute;
                transform: translate(-50%,-50%);
              top: 50%;
              left: 50%;
              /*font-family: Raleway;*/
              padding: 10px;
              width: 50%;
              min-width: 300px;
              
              
               height: 95%;
/*    width: 400px;
    background-color: rgba(255,255,255,0.13);
    position: absolute;
    transform: translate(-50%,-50%);
    top: 50%;
    left: 50%;
    border-radius: 10px;
    backdrop-filter: blur(10px);
    border: 2px solid rgba(255,255,255,0.1);
    box-shadow: 0 0 40px rgba(8,7,16,0.6);
    padding: 70px 45px;*/
            }

            h1 {
              text-align: center;  
            }
            
            .form-row span{
                display: inline-block;
                box-sizing: border-box;
                width: 250px;
                padding-right: 25px;
                margin-left: 15px;
                margin-bottom: 20px;
            }
            
            #bookPurpose{
                padding: 10px;
                font-size: 17px;
                border: 1px solid #aaaaaa;
            }

            input {
              padding: 10px;
/*              width: 100%;*/
              font-size: 17px;
              /*font-family: Raleway;*/
              border: 1px solid #aaaaaa;
            }


            input.invalid {
              background-color: #ffdddd;
            }

     
            .tab {
              display: none;
            }

            button {
              background-color: #04AA6D;
              color: #ffffff;
              border: none;
              padding: 10px 20px;
              font-size: 17px;
              cursor: pointer;
            }

            button:hover {
              opacity: 0.8;
            }

            #prevBtn {
              background-color: #bbbbbb;
            }

            .step {
              height: 15px;
              width: 15px;
              margin: 0 2px;
              background-color: #bbbbbb;
              border: none;  
              border-radius: 50%;
              display: inline-block;
              opacity: 0.5;
            }

            .step.active {
              opacity: 1;
            }

            .step.finish {
              background-color: #04AA6D;
            }
            
            .modal {
                display: none; 
                position: fixed; 
                z-index: 1; 
                left: 0;
                top: 0;
                width: 100%; 
                height: 100%; 
                overflow: auto;

                background-color: #474e5d;
                padding-top: 50px;
            }

    
            .modal-content {
                background-color: #fefefe;
                margin: 5% auto 15% auto; 
                border: 1px solid #888;
                width: 80%; 
            }
            
            .container {
                padding: 16px;
                text-align: left;
                background-color: #ffffff;
                margin: 35px;
            }
            
            .clearfix::after {
                content: "";
                clear: both;
                display: table;
                }

            #timeDetails{
                display:flex;
            }
            
            #guestDetails{
                display:flex;
            }
            
        </style>
    </head>
    <body>
        

        

        
        <!-- 
            1 08:00 to 08:59
            2 09:00 to 09:59
            3 10:00 to 10:59
            4 11:00 to 11:59
            5 12:00 to 12:59
            6 13:00 to 13:59
            7 14:00 to 14:59
            8 15:00 to 15:59
            9 16:00 to 16:59
            10 17:00 to 17:59
            11 18:00 to 18:59
            12 19:00 to 19:59
            13 20:00 to 20:59
            14 21:00 to 21:59
            15 22:00 to 22:59

            s:2 02:00
            e:2 02:59
        
            s:3 3:00
            e:6 6:59
        -->
        <div class="banner">
            
            <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="welcome.jsp">Home</a></li>
                    <li><a href="personalAccount.jsp">My Account</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
            
        <form id="bookForm" method="post" action="EditBooking">
            
            <input type="hidden" name="action" value="add" />
            
            <input name="username" type="hidden" value="<%= username %>"/>
            <input name="v_id" type="hidden" value="<%= v_id %>"/>
            <input name="fee" id="fee" type="hidden" value="<%= vFee %>"/>
            <input name="capacity" type="hidden" value="<%= vCap %>" />
            
            
            
            
            <h1>Booking</h1>
            <!-- One "tab" for each step in the form: -->
            <div class="tab">
                <h2>Basic Info:</h2>
                
                <div class="form-row">
                    <label>
                        <span class="form-row-name">Venue Name</span> 
                        <input name="vName" type="text" value="<%= vName %>" readonly="true" />
                    </label>
                </div>
                
                <div class="form-row">
                    <label>
                        <span>Venue Location</span>
                        <input name="vName" type="text" value="<%= vLocation %>" readonly="true" />
                    </label>  
                </div>
                
                <div class="form-row">
                    <label>
                    <span>First Name</span>
                    <input placeholder="First name..." oninput="this.className = ''" name="fName" value="<%= firstName %>" type="text" id="fName" >
                    </label>  
                </div>
              
                <div class="form-row">
                    <label>
                        <span>Last Name</span>
                        <input placeholder="Last name..." oninput="this.className = ''" type="text" name="lName"  value="<%= lastName %>" id="lName" >
                    </label>  
                </div>
                    
                <div class="form-row">
                    <label>
                        <span>Phone Number</span>
                        <input placeholder="Phone Number..." oninput="this.className = ''" name="phone" value="<%= bookingPhone %>" id="phone" >
                    </label>
                </div>
                   
                <div class="form-row">
                    <label>
                        <span>Email</span>
                        <input placeholder="Email..." oninput="this.className = ''" name="email" value="<%= bookingEmail %>" id="email">
                    </label>
                </div>
                    
                <div class="form-row">
                    <label>
                        <span>Purpose</span>
                        <select oninput="this.className = ''" name="purpose" id="bookPurpose">
                            <option value="Marriage">Marriage</option>
                            <option value="Party">Party</option>
                            <option value="Event">Event</option>
                            <option value="Company Activities">Company Activities</option>
                        </select>
                    </label>
                </div>
              
            </div>
                
            <div class="tab">
                <h2>Datetime Info:    </h2>
                <div class="form-row">
                    <label>  
                        <span>Date</span>
                        <input name="date" id="bookDate" type="date" oninput="this.className = ''" min="<?= date('Y-m-d'); ?>"  > 
                        <input type="button" id="dateTimeBtn" value="Timeslot" style="margin-left:30px;">
                    </label> 
                </div>

                <div class="form-row">
                    <label>  
                        <span>Start Time</span>
                        <input name="startTime" readonly="true" id="startTime" type="text" placeholder="Start Time..." oninput="this.className = ''"   > 
                    </label>
                </div>
                
                <div class="form-row">
                    <label>  
                        <span>End Time</span>
                        <input name="endTime" readonly="true" id="endTime" type="text" placeholder="End Time..." oninput="this.className = ''"   > 
                    </label>
                </div>
                
                <div class="form-row">
                    <label>  
                        <span>Booking Fee</span>
                        <input name="fee1" readonly="true" id="fee1" type="text" placeholder="Booking Fee..." oninput="this.className = ''"   > 
                    </label>
                </div>  
                
                <input name="st_hidden" id="st_hidden" type="hidden" />
                <input name="et_hidden" id="et_hidden" type="hidden" />
                
            </div>
                    
            <div class="tab">
                <h2>Guests Info:</h2>
                <div class="form-row">
                    <label>  
                        <span>Guest Number</span>
                        <input name="guestNo" id="guestNo" type="number" min="1" max="<%= vCap %> " placeholder="Guest Number..." oninput="this.className = ''"   > 
                        <input type="button" class="addGuestBtn" value="Add">
                    </label>
                </div>
                
                <div class="form-row">
                        <label>  
                            <span>Guests Added</span>
                            <input name="ga" id="ga" readonly="true" type="text" placeholder="Please add guest..." oninput="this.className = ''"   > 
                        </label>
                </div>     
            </div>
            <div class="tab">
                <h1>Confirm Info:</h1>
                <div style="border:1px ">
                    
                    <h2>Basic Info:</h2>
                    <div class="form-row">
                        <label>
                            <span class="form-row-name">Venue Name</span> 
                            <input name="c_vName" type="text" value="<%= vName %>" id="c_vName" readonly="true" />
                        </label>
                    </div>

                    <div class="form-row">
                        <label>
                            <span>Venue Location</span>
                            <input name="c_location" type="text" value="<%= vLocation %>" id="c_location" readonly="true" />
                        </label>  
                    </div>

                   <div class="form-row">
                        <label>
                            <span>First Name</span>
                            <input placeholder="First name..." oninput="this.className = ''" name="c_fName" id="c_fName" type="text" readonly="true" >
                        </label>  
                    </div>

                    <div class="form-row">
                        <label>
                            <span>Last Name</span>
                            <input placeholder="Last name..." oninput="this.className = ''" name="c_lName"  id="c_lName" type="text" readonly="true" >
                        </label>  
                    </div>

                    <div class="form-row">
                        <label>
                            <span>Phone Number</span>
                            <input placeholder="Phone Number..." oninput="this.className = ''" name="c_phone" id="c_phone" type="text" readonly="true" >
                        </label>
                    </div>

                    <div class="form-row">
                        <label>
                            <span>Email</span>
                            <input placeholder="Email..." oninput="this.className = ''" name="c_email" id="c_email" type="text" readonly="true" >
                        </label>
                    </div>

                    <div class="form-row">
                        <label>
                            <span>Purpose</span>
                            <input placeholder="Purpose..." oninput="this.className = ''" name="c_purpose" id="c_purpose" type="text" readonly="true" >
                        </label>
                    </div>

                </div>

                <div style="border:1px ">
                    <h2>Datetime Info:</h2>
                    <div class="form-row">
                        <label>  
                            <span>Date</span>
                            <input name="c_bookDate" id="c_bookDate" type="text" oninput="this.className = ''" readonly="true" > 
                        </label> 
                    </div>

                    <div class="form-row">
                        <label>  
                            <span>Start Time</span>
                            <input name="startTime" id="c_startTime" type="text" placeholder="Start Time..." oninput="this.className = ''" readonly="true"   > 
                        </label>
                    </div>

                    <div class="form-row">
                        <label>  
                            <span>End Time</span>
                            <input name="endTime" id="c_endTime" type="text" placeholder="End Time..." oninput="this.className = ''"  readonly="true"  > 
                        </label>
                    </div>
                    
                    <div class="form-row">
                        <label>  
                            <span>Booking Fee</span>
                            <input name="c_fee1" id="c_fee1" type="text" placeholder="Booking Fee..." oninput="this.className = ''"  readonly="true"  > 
                        </label>
                    </div>   

                </div>
                 
                
                <div style="border:1px ">
                    <h2>Guest Info:</h2>
                    <div class="form-row">
                        <label>  
                            <span>Guest Number</span>
                            <input name="c_guestNo" id="c_guestNo" type="number" placeholder="Guest Number..." oninput="this.className = ''" readonly="true"   > 
                            <input type="button" class="addGuestBtn" value="Add">
                        </label>
                    </div>
                </div>
                
                        
                        
                        
                        
            </div>
            
            <div style="overflow:auto;">
              <div style="float:right;">
                <button type="button" id="prevBtn" onclick="nextPrev(-1)">Previous</button>
                <button type="button" id="nextBtn" onclick="nextPrev(1)">Next</button>
              </div>
            </div>
            
            <!-- Circles which indicates the steps of the form: -->
            <div style="text-align:center;margin-top:40px;">
              <span class="step"></span>
              <span class="step"></span>
              <span class="step"></span>
              <span class="step"></span>
            </div>
            
        



                    <div id="id01" class="modal">
                    <br/>
                    <span onclick="document.getElementById('id01').style.display='none'" class="close" title="Close Modal">×</span>
                    <!-- <div class="modal-content"> -->

                        <div class="container">
                            <h1 id="time_title">Time</h1>
                            
                            <label id="getTrJdNo" ></label> 
                        
                            <div id="timeDetails" style=" margin:3%;">      
                        

                                <fieldset id="timeDetails_1" style="padding: 10px; width:90%; margin-left:3%; height:50%;">

                                    <div>   
                                       <label>
                                            <span>
                                                Start Time
                                            </span>
                                            <select oninput="this.className = ''" name="startTime_2" id="startTime_2">
                                                <option value="8">08:00</option>
                                                <option value="9">09:00</option>
                                                <option value="10">10:00</option>
                                                <option value="11">11:00</option>
                                                <option value="12">12:00</option>
                                                <option value="13">13:00</option>
                                                <option value="14">14:00</option>
                                                <option value="15">15:00</option>
                                                <option value="16">16:00</option>
                                                <option value="17">17:00</option>
                                                <option value="18">18:00</option>
                                                <option value="19">19:00</option>
                                                <option value="20">20:00</option>
                                                <option value="21">21:00</option>
                                                <option value="22">22:00</option>
                                            </select>
                                        </label>
                                        
                                        <label>
                                            <span>
                                                End Time
                                            </span>
                                            <select oninput="this.className = ''" name="endTime_2" id="endTime_2">
                                                <option value="8">08:59</option>
                                                <option value="9">09:59</option>
                                                <option value="10">10:59</option>
                                                <option value="11">11:59</option>
                                                <option value="12">12:59</option>
                                                <option value="13">13:59</option>
                                                <option value="14">14:59</option>
                                                <option value="15">15:59</option>
                                                <option value="16">16:59</option>
                                                <option value="17">17:59</option>
                                                <option value="18">18:59</option>
                                                <option value="19">19:59</option>
                                                <option value="20">20:59</option>
                                                <option value="21">21:59</option>
                                                <option value="22">22:59</option>
                                                
                                            </select>
                                        </label>
                                        
                                        <div id="timeTable_div">
                                            
                                            <table id="timeTable">
                                                <tr>
                                                    <th>Start Time</th>
                                                    <th>End Time</th>
                                                </tr>
                                                
                                                <tr id="timeTable_8" class="timeTable_tr">
                                                    <td>08:00</td>
                                                    <td>08:59</td>
                                                </tr>
                                                <tr id="timeTable_9" class="timeTable_tr">
                                                    <td>09:00</td>
                                                    <td>09:59</td>
                                                </tr>
                                                <tr id="timeTable_10" class="timeTable_tr">
                                                    <td>10:00</td>
                                                    <td>10:59</td>
                                                </tr>
                                                <tr id="timeTable_11" class="timeTable_tr">
                                                    <td>11:00</td>
                                                    <td>11:59</td>
                                                </tr>
                                                <tr id="timeTable_12" class="timeTable_tr">
                                                    <td>12:00</td>
                                                    <td>12:59</td>
                                                </tr>
                                                <tr id="timeTable_13" class="timeTable_tr">
                                                    <td>13:00</td>
                                                    <td>13:59</td>
                                                </tr>
                                                <tr id="timeTable_14" class="timeTable_tr">
                                                    <td>14:00</td>
                                                    <td>14:59</td>
                                                </tr>
                                                <tr id="timeTable_15" class="timeTable_tr">
                                                    <td>15:00</td>
                                                    <td>15:59</td>
                                                </tr>
                                                <tr id="timeTable_16" class="timeTable_tr">
                                                    <td>16:00</td>
                                                    <td>16:59</td>
                                                </tr>
                                                <tr id="timeTable_17" class="timeTable_tr">
                                                    <td>17:00</td>
                                                    <td>17:59</td>
                                                </tr>
                                                <tr id="timeTable_18" class="timeTable_tr">
                                                    <td>18:00</td>
                                                    <td>18:59</td>
                                                </tr>
                                                <tr id="timeTable_19" class="timeTable_tr">
                                                    <td>19:00</td>
                                                    <td>19:59</td>
                                                </tr>
                                                <tr id="timeTable_20" class="timeTable_tr">
                                                    <td>20:00</td>
                                                    <td>20:59</td>
                                                </tr>
                                                <tr id="timeTable_21" class="timeTable_tr">
                                                    <td>21:00</td>
                                                    <td>21:59</td>
                                                </tr>
                                                <tr id="timeTable_22" class="timeTable_tr">
                                                    <td>22:00</td>
                                                    <td>22:59</td>
                                                </tr>   
                                            </table>
                                            
                                        </div>
                                        
                                    </div>
                                    
                                </fieldset>
            
                            </div>

                        
                            <div class="clearfix">
                                <button type="button" id="confirmBtn">Confirm</button>
                                <button type="button" onclick="document.getElementById('id01').style.display='none'" class="cancelBtn">Cancel</button>
                                
                            </div>
                            
                        </div>

                </div>
                

                
                <div id="id02" class="modal">
                    <br/>
                    <span onclick="document.getElementById('id02').style.display='none'" class="close" title="Close Modal">×</span>
                    <!-- <div class="modal-content"> -->

                    <div class="container">
                        <h1>Guest</h1>

                        <div id="guestDetails" style=" margin:3%;">      

                            <fieldset id="guestDetails_1" style="padding: 10px; width:90%; margin-left:3%; height:50%;"> 
                                <div id="guestTable_div">
                                    <table id="guestTable">
                                        <tr>
                                            <th>Name</th>
                                            <th>Email</th>
                                        </tr>
                                    </table>
                                </div>
                            </fieldset>

                        </div>


                        <div class="clearfix">
                            <button type="button" id="confirmBtn_2">Confirm</button>
                            <button type="button" onclick="document.getElementById('id02').style.display='none'" class="cancelBtn_2">Cancel</button>

                        </div>

                    </div>
                </div>
            </form> 
        </div>
            
<script>
var currentTab = 0; 
showTab(currentTab); 

function showTab(n) {
  var x = document.getElementsByClassName("tab");
  x[n].style.display = "block";
 
  if (n == 0) {
    document.getElementById("prevBtn").style.display = "none";
  } else {
    document.getElementById("prevBtn").style.display = "inline";
  }
  if (n == (x.length - 1)) {
    document.getElementById("nextBtn").innerHTML = "Submit";
  } else {
    document.getElementById("nextBtn").innerHTML = "Next";
  }
  
  fixStepIndicator(n)
}

function nextPrev(n) {
  
  var x = document.getElementsByClassName("tab");
  if (n == 1 && !validateForm()) return false;
  x[currentTab].style.display = "none";
  currentTab = currentTab + n;
  if (currentTab >= x.length) {
    alert("Order Created");
    
    document.getElementById("bookForm").submit();
    return false;
  }
  showTab(currentTab);
}

function validateForm() {
 
  var x, y, i, valid = true;
  x = document.getElementsByClassName("tab");
  y = x[currentTab].getElementsByTagName("input");
  for (i = 0; i < y.length; i++) {
    if (y[i].value == "") {
      y[i].className += " invalid";
      valid = false;
    }
  }

  if (valid) {
    document.getElementsByClassName("step")[currentTab].className += " finish";
  }
  return valid;
}

function fixStepIndicator(n) {

  var i, x = document.getElementsByClassName("step");
  for (i = 0; i < x.length; i++) {
    x[i].className = x[i].className.replace(" active", "");
  }

  x[n].className += " active";
}
</script>
                
                <script>
                   
                    var modal = document.getElementById('id01');
                    var modal2 = document.getElementById('id01');
                    
                    window.onclick = function(event) {
                        if (event.target == modal) {
                            modal.style.display = "none";
                        }else if(event.target == modal2) {
                            modal2.style.display = "none";
                        }
                    }
                </script>         
                
               
            
    </body>
</html>
