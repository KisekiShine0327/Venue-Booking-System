<%-- 
    Document   : PurposeReport
    Created on : 2023年5月10日, 下午5:10:26
    Author     : user
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
    <script type="text/javascript">
      google.charts.load("current", {packages:["corechart"]});
      google.charts.setOnLoadCallback(drawChart);
      function drawChart() {
 
          
        var TotalParty = parseInt(document.getElementById("totalPartyNum").value);
        var TotalMarriage = parseInt(document.getElementById("totalMarriageNum").value);
        var TotalCompany = parseInt(document.getElementById("totalCompanyNum").value);
        var TotalEvent = parseInt(document.getElementById("totalEventNum").value);
 
//        alert(TotalCompany);
        
        var data = google.visualization.arrayToDataTable([
          ['Task', 'Usage'],
          ['Party',TotalParty],
          ['Marriage',TotalMarriage],
          ['Company',TotalCompany],
          ['Event',TotalEvent]
        ]);
        var options = {
          title: 'Booking Purpose',
          pieHole: 0.4,
        };

        var chart = new google.visualization.PieChart(document.getElementById('donutchart'));
        chart.draw(data, options);
        
        
      }
    </script>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/Report.css">
        <title>Report Page</title>
    </head>
    <body>
        <div class="banner">
            <% 
             String totalParty = (String)request.getAttribute("getPartyNum").toString();
             String totalMarriage = (String)request.getAttribute("getMarriageNum").toString();
             String totalCompany = (String)request.getAttribute("getCompanyNum").toString();
             String totalEvent = (String)request.getAttribute("getEventNum").toString();

        %>
        <input type="hidden" id="totalPartyNum" value="<%=totalParty%>"/>
        <input type="hidden" id="totalMarriageNum" value="<%=totalMarriage%>"/>
        <input type="hidden" id="totalCompanyNum" value="<%=totalCompany%>"/>
        <input type="hidden" id="totalEventNum" value="<%=totalEvent%>"/>

             <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="seniorMain.jsp">Home</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
            <div class="content">
                <h1>Report</h1>
                <div id="donutchart" style="width: 900px; height: 500px; margin-left: 25%;"></div>
            </div>
        </div>
    </body>
</html>
