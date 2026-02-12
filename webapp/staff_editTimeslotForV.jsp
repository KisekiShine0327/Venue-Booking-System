<%-- 
    Document   : staff_editTimeslotForV
    Created on : 2023年5月6日, 下午10:33:03
    Author     : s1919
--%>

<%@page import="java.util.*, ict.bean.*" %>
<jsp:useBean id="editVTimeslist" scope="request" class="java.util.ArrayList<ict.bean.TimeslotBean>" />

<% 
//    ArrayList<TimeslotBean> editVTimeslist  = (ArrayList<TimeslotBean>)request.getAttribute("editVTimeslist");
    String vid = (String)request.getAttribute("tVid");
//    out.println("<input type='text' name='vid'  value='"+ vid +"'>");

    int timeslotCount = 0;
    for(int i = 0; i<editVTimeslist.size(); i++){

        out.println("<input type='hidden' name='timeslotDate"+ i +"' id='timeslotDate"+ i +"' value='"+ editVTimeslist.get(i).getDate() +"' class='timeslotDate'>");
        out.println("<input type='hidden' name='timeslotStartTime"+ i +"' id='timeslotStartTime"+ i +"' value='"+ editVTimeslist.get(i).getStartTime() +"' class='timeslotStartTime' >");
        out.println("<input type='hidden' name='timeslotEndTime"+  i +"' id='timeslotEndTime"+  i +"' value='"+  editVTimeslist.get(i).getEndTime() +"' class='timeslotEndTime' >");
        timeslotCount = editVTimeslist.size();
    }   
    out.println("<input type='hidden' name='timeslotCount' id='timeslotCount' value='"+ timeslotCount +"'>");
    

%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/editTimeSlot.css">
        <title>Handle Timeslot Page</title>
        
        <style>
            .timeTable_tr {
                background-color:blue;
                color: black;
            }

            input[type=reset]{
                width: 200px;
                padding: 15px 0;
                text-align: center;
                margin: 0 auto;
                border-radius: 25px;
                font-weight: bold;
                border: 2px solid #009688;
                background: transparent;
                color: #fff;
                cursor: pointer;
                position: relative;
                overflow: hidden;
            }

            input[type=reset]:hover span{
                width: 100%;
            }

            input[type=reset]:hover {
                background-color: #009688;
                border: none;
            }
            #startTime_2 {
                color:black;
            }
            #startTime_2{
                color:black;
            }
             #endTime_2 {
                color:black;
            }
            #endTime_2 *{
                color:black;
            }
            #confirmTime{
                width: 100px;
                padding: 15px 0;
                text-align: center;
                margin: 0 auto;
                border-radius: 25px;
                font-weight: bold;
                border: 2px solid #009688;
                background: transparent;
                color: #fff;
                cursor: pointer;
                position: relative;
                overflow: hidden
            }
            
            #confirmTime:hover span{
                width: 100%;
            }
            
            #confirmTime:hover{
                background-color: #009688;
                border: none;
            }
        </style>

        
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
                
                $("#bookDate").click(function(){
                    $(this).attr('min', today);
                });
                
                var DateList=[];
                var timeslotCount = $("#timeslotCount").val();
                
                for(var x1=0; x1<timeslotCount; x1++){
                    DateList.push({
                        date: $("#timeslotDate" + x1).val(),
                        startTime: $("#timeslotStartTime" + x1).val(),
                        endTime: $("#timeslotEndTime" + x1).val()
                    });
                }  
                
                $("#bookDate").change(function(){ 
                    $("#startTime").val("");
                    $("#endTime").val("");
                                      
                    $(".timeTable_tr").css("background-color", "blue");    
                    for(var i2=0; i2<DateList.length; i2++){
                        if(DateList[i2].date ==  $("#bookDate").val()){
                            for(var x2=DateList[i2].startTime; x2<=DateList[i2].endTime; x2++){
                                    $("#timeTable_"+ x2).css("background-color", "red");
                            }
                        }
                    }                    
                });
                
                var isSeleted = false;
                $("#confirmTime").click(function(){
                    var st2 = parseInt($("#startTime_2").val());
                    var et2 = parseInt($("#endTime_2").val());

                    for(var i2=0; i2<DateList.length; i2++){
                        
                        if($("#bookDate").val() == DateList[i2].date){
                            for(var x2=st2; x2<=et2; x2++){
                                for(var x3=DateList[i2].startTime; x3<=DateList[i2].endTime; x3++){
                                    if(x3 == x2){
                                        isSeleted = true;
                                    }
                                }
                            }
                        }
                        
                    }

                    if(st2 > et2 || isSeleted == true || $("#bookDate").val()== ""){
                        alert("invalid");
                    }else{
                        $("#startTime").val(getTime(st2, 'start'));
                        $("#endTime").val(getTime(et2, 'end')); 
                        
                        $("#st_hidden").val(st2);
                        $("#et_hidden").val(et2);  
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
                
                
                
            })
        </script>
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
            <div class="content">
                <br/>
                <br/>
       
        
        <form method="post" action="EditVenue">
             <h3>Handle Timeslot</h3>
        <input name="action"  type="hidden" value="addTimeslotForV"  >     
        <input  name="vid" type="text" value="<%= vid %>">
        <input name="st_hidden" id="st_hidden" type="hidden"  requird="true"> 
        <input name="et_hidden" id="et_hidden" type="hidden"  requird="true" > 
        
        <div id="timeDetails" style=" margin:3%;">      
            <fieldset id="timeDetails_1" style="padding: 10px; width:90%; margin-left:3%;">
                
                <p>
                <label style="margin:10px">  
                    <span>Date</span>
                    <input name="bookDate" id="bookDate" type="date" min="<?= date('Y-m-d'); ?>"  style="margin:10px" required="true" > 
                </label> 
                </p>
                
                <p>
                <label style="margin:10px">  
                    <span>Start Time</span>
                    <input name="startTime" id="startTime" type="text" style="margin:10px" required="true"  >  
                </label> 
                </p>
                
                <p>
                <label style="margin:10px">  
                    <span>End Time</span>
                    <input name="endTime" id="endTime" type="text" style="margin:10px" required="true"   >  
                </label> 
                </p>
                
                
                <div>   
                   <label>
                        <span>
                            Start Time
                        </span>
                        <select oninput="this.className = ''" name="startTime_2" id="startTime_2" >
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
                        <input type="button" name="confirmTime" id="confirmTime" value="Confirm">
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
                <input type="submit" value="Submit">
                <input type="reset" value="Clear">
            </fieldset>
            <input onclick="location.href='HandleVenue?action=getEditVenue&id=<%= vid %>'" class="backButton" type="button" value="Back">
        </div>
        </form>
        
        
            </div>
</div>
        
    </body>
</html>
