<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
<title>Booking Successful</title>
<style>
body{
    font-family:Arial;
    background:linear-gradient(120deg,#141E30,#243B55);
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
}
.card{
    background:white;
    padding:40px;
    border-radius:15px;
    text-align:center;
    box-shadow:0 10px 30px rgba(0,0,0,0.4);
    width:420px;
}
h1{color:#2ecc71;}
p{color:#555;font-size:15px;margin-top:10px;}

.buttons{
    margin-top:25px;
    display:flex;
    justify-content:center;
    gap:15px;
}
a{
    padding:12px 22px;
    background:#ff4757;
    color:white;
    text-decoration:none;
    border-radius:25px;
    font-size:14px;
}
a.view{
    background:#1e90ff;
}
a:hover{
    opacity:0.9;
}
</style>
</head>

<body>

<div class="card">
    <h1>Booking Confirmed!</h1>
    <p>Your movie tickets have been booked successfully.</p>
    <p>You can view all your tickets anytime from <b>My Bookings</b>.</p>

    <div class="buttons">
        <a href="userDashboard.jsp">Dashboard</a>
        <a href="viewMyBookings" class="view">View My Bookings</a>
    </div>
</div>

</body>
</html>
