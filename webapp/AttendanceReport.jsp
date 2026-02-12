<%-- 
    Document   : AttendanceReport
    Created on : 2023年5月11日, 上午10:53:31
    Author     : user
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
   <head>
        
    <script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
    <script type="text/javascript">
      google.charts.load('current', {'packages':['corechart']});
      google.charts.setOnLoadCallback(drawChart);

      function drawChart() {
        
        var getBookingCheck = parseInt(document.getElementById("checkInNum").value);
        var getTotal = parseInt(document.getElementById("totalNum").value);
        
        var bookR = (getBookingCheck/getTotal)*100;
        var others = 100-bookR;
        var data = google.visualization.arrayToDataTable([
          ['Task', 'Hours per Day'],
          ['Check-in', bookR],
          ['Confirmed-only', others]
        ]);
        
//        alert(getTotal+" "+getBookingCheck+" "+bookR+" "+others);

        var options = {
          title: 'Attendance List'
        };

        var chart = new google.visualization.PieChart(document.getElementById('piechart'));

        chart.draw(data, options);
      }
     </script>
     <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
     <link rel="stylesheet" href="css/Report.css">
        <title>Attendance Report Page</title>
    </head>
    <body>
        <div class="banner">
        <%
            String totalBooking = (String) request.getAttribute("getTotalBooking").toString();
            String booking = (String) request.getAttribute("getBookingNum").toString();
        %>
        
        <input type="hidden" id="totalNum" value="<%=totalBooking%>"/>
        <input type="hidden" id="checkInNum" value="<%=booking%>"/>
        <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="seniorMain.jsp">Home</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
        <div class="content">
                <h1>Report</h1>
                <div id="piechart" style="width: 900px; height: 500px; margin-left: 25%;"></div>
            </div>
        </div>
    </body>
</html>