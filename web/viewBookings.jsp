<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>Admin - View Bookings</title>
<style>
body{
    font-family:Arial;
    background:#eef2f7;
    padding:30px;
}
h2{
    text-align:center;
    margin-bottom:25px;
}
table{
    width:100%;
    border-collapse:collapse;
    background:white;
    box-shadow:0 10px 30px rgba(0,0,0,0.15);
}
th, td{
    padding:12px;
    border-bottom:1px solid #ddd;
    text-align:center;
}
th{
    background:#1f2533;
    color:white;
}
.status{
    font-weight:bold;
    color:green;
}
.back{
    display:block;
    margin:25px auto;
    width:220px;
    text-align:center;
    padding:12px;
    background:#ff4757;
    color:white;
    text-decoration:none;
    border-radius:25px;
}
</style>
</head>
<body>

<h2>All Bookings (Admin Panel)</h2>

<table>
<tr>
    <th>Booking ID</th>
    <th>User</th>
    <th>Movie</th>
    <th>Theatre</th>
    <th>Show Date</th>
    <th>Show Time</th>
    <th>Seats</th>
    <th>Status</th>
    <th>Booked On</th>
</tr>

<%
List<String[]> bookings = (List<String[]>) request.getAttribute("bookings");

if(bookings != null && !bookings.isEmpty()){
    for(String[] b : bookings){
%>
<tr>
    <td><%= b[0] %></td>
    <td><%= b[1] %></td>
    <td><%= b[2] %></td>
    <td><%= b[3] %></td>
    <td><%= b[4] %></td>
    <td><%= b[5] %></td>
    <td><%= b[6] %></td>
    <td class="status"><%= b[7] %></td>
    <td><%= b[8] %></td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="9">No bookings found</td>
</tr>
<%
}
%>

</table>

<a href="adminDashboard.html" class="back">Back to Admin Dashboard</a>

</body>
</html>
