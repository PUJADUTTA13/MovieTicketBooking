<%@ page session="true" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<title>User Dashboard</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins',sans-serif;
}

body{
    background:#f2f2f2;
}

/* NAVBAR */
.navbar{
    background:#1f2533;
    color:white;
    padding:16px 50px;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.navbar span{
    font-size:16px;
}

/* WELCOME */
.welcome{
    background:linear-gradient(to right,#ff3d49,#ff6f61);
    color:white;
    padding:50px 20px;
    text-align:center;
}

.welcome h1{
    font-size:32px;
    margin-bottom:10px;
}

/* DASHBOARD */
.dashboard{
    display:flex;
    justify-content:center;
    gap:35px;
    margin-top:40px;
    padding-bottom:60px;
}

/* CARD */
.card{
    background:white;
    width:300px;
    padding:35px 30px;
    border-radius:18px;
    box-shadow:0 12px 28px rgba(0,0,0,0.12);
    text-align:center;
    transition:0.3s ease;
}

.card:hover{
    transform:translateY(-8px);
}

/* ICON */
.icon{
    font-size:52px;
    color:#ff3d49;
    margin-bottom:18px;
}

.card h3{
    font-size:20px;
    margin-bottom:12px;
    color:#222;
}

.card p{
    font-size:14px;
    color:#555;
    line-height:1.6;
    margin-bottom:25px;
}

/* BUTTON */
.card button{
    background:#ff3d49;
    color:white;
    border:none;
    padding:12px 30px;
    border-radius:30px;
    cursor:pointer;
    font-size:15px;
    font-weight:500;
}

.card button:hover{
    background:#e63640;
}

/* FOOTER */
.footer{
    background:#1f2533;
    color:#aaa;
    text-align:center;
    padding:14px;
    font-size:13px;
}
</style>

<script>
history.pushState(null,null,location.href);
window.onpopstate=function(){
    window.location.href="index.html";
};
</script>
</head>

<body>

<!-- NAVBAR -->
<div class="navbar">
    <span>Welcome, <%= username %></span>
</div>

<!-- WELCOME -->
<div class="welcome">
    <h1>Book Movies. Enjoy Shows.</h1>
    <p>Fast | Easy | Secure Ticket Booking</p>
</div>

<!-- DASHBOARD -->
<div class="dashboard">

    <div class="card">
        <div class="icon"><i class="fas fa-ticket-alt"></i></div>
        <h3>Book Ticket</h3>
        <p>Select movie, theatre, show time and book seats instantly.</p>
        <form action="selectCity">
            <button>Book Now</button>
        </form>
    </div>

    <div class="card">
        <div class="icon"><i class="fas fa-receipt"></i></div>
        <h3>My Bookings</h3>
        <p>View all your booked tickets and show details.</p>
        <form action="viewMyBookings">
            <button>View Tickets</button>
        </form>
    </div>

    <div class="card">
        <div class="icon"><i class="fas fa-sign-out-alt"></i></div>
        <h3>Logout</h3>
        <p>Logout safely from your account.</p>
        <form action="index.html">
            <button>Logout</button>
        </form>
    </div>

</div>

<!-- FOOTER -->
<div class="footer">
    © 2025 Movie Booking System
</div>

</body>
</html>
