<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
<title>Confirm Booking</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins', sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(120deg,#141E30,#243B55);
}

.card{
    background:#fff;
    width:420px;
    padding:35px;
    border-radius:16px;
    box-shadow:0 15px 35px rgba(0,0,0,0.3);
}

.card h2{
    text-align:center;
    margin-bottom:25px;
    color:#222;
}

label{
    font-size:14px;
    color:#444;
}

input[type=number]{
    width:100%;
    margin-top:8px;
    padding:12px;
    border-radius:8px;
    border:1px solid #ccc;
    font-size:15px;
}

input[type=number]:focus{
    outline:none;
    border-color:#ff4757;
}

button{
    width:100%;
    margin-top:25px;
    padding:14px;
    background:#ff4757;
    color:#fff;
    border:none;
    border-radius:30px;
    font-size:16px;
    font-weight:600;
    cursor:pointer;
    transition:0.3s;
}

button:hover{
    background:#e84118;
}

.note{
    margin-top:15px;
    font-size:13px;
    color:#777;
    text-align:center;
}
</style>
</head>

<body>

<div class="card">
    <h2>Confirm Your Booking</h2>

    <form action="confirmBooking" method="post">

        <!-- ? MUST: showtime id -->
        <input type="hidden" name="showtime_id"
               value="<%= request.getParameter("showtime_id") %>">

        <label>Number of Seats</label>
        <input type="number" name="seats" min="1" required>

        <button type="submit">Confirm Booking</button>
    </form>

    <div class="note">
        Seats once booked cannot be cancelled.
    </div>
</div>

</body>
</html>
