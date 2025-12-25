<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Showtime</title>
    <style>
        body { font-family: Arial,sans-serif; background: linear-gradient(120deg,#141E30,#243B55); height:100vh; display:flex; justify-content:center; align-items:center; }
        .card { background:#fff; width:420px; padding:30px; border-radius:12px; box-shadow:0 10px 30px rgba(0,0,0,0.3); }
        h2 { text-align:center; margin-bottom:25px; color:#333; }
        label { font-weight:bold; display:block; margin-top:12px; color:#444; }
        input, select { width:100%; padding:10px; margin-top:6px; border-radius:6px; border:1px solid #ccc; font-size:14px; }
        .time-select { display:flex; gap:10px; }
        .time-select select { flex:1; }
        button { width:100%; margin-top:20px; padding:12px; background:#ff4757; color:white; border:none; border-radius:8px; font-size:16px; cursor:pointer; transition:0.3s; }
        button:hover { background:#e84118; }
        a { display:block; text-align:center; margin-top:15px; text-decoration:none; color:#2563eb; }
    </style>
    <script>
        var movieTheatreMap = {};
        <% 
            List<String[]> movies = (List<String[]>) request.getAttribute("movies");
            if(movies != null){
                for(String[] m : movies){
        %>
        movieTheatreMap[<%= m[0] %>] = <%= m[2] %>;
        <% } } %>

        function filterTheatres() {
            var movieSelect = document.getElementById("movieSelect");
            var theatreSelect = document.getElementById("theatreSelect");
            var selectedMovieId = movieSelect.value;

            for(var i=0;i<theatreSelect.options.length;i++){
                theatreSelect.options[i].style.display = "none";
            }
            theatreSelect.selectedIndex = 0;

            if(selectedMovieId=="") return;

            var theatreId = movieTheatreMap[selectedMovieId];

            for(var i=0;i<theatreSelect.options.length;i++){
                if(theatreSelect.options[i].value == theatreId){
                    theatreSelect.options[i].style.display = "block";
                    theatreSelect.selectedIndex = i;
                }
            }
        }
    </script>
</head>
<body>
<div class="card">
    <h2>Add Showtime</h2>
    <form action="addShowtime" method="post">

        <label>Select Movie</label>
        <select name="movie_id" id="movieSelect" onchange="filterTheatres()" required>
            <option value="">-- Select Movie --</option>
            <%
                if(movies != null){
                    for(String[] m : movies){
            %>
            <option value="<%= m[0] %>"><%= m[1] %></option>
            <%      }
                } 
            %>
        </select>

        <label>Select Theatre</label>
        <select name="theatre_id" id="theatreSelect" required>
            <option value="">-- Select Theatre --</option>
            <%
                List<String[]> theatres = (List<String[]>) request.getAttribute("theatres");
                if(theatres != null){
                    for(String[] t : theatres){
            %>
            <option value="<%= t[0] %>"><%= t[1] %></option>
            <%      }
                } 
            %>
        </select>

        <label>Show Date</label>
        <input type="date" name="show_date" required>

        <label>Show Time</label>
        <div class="time-select">
            <select name="show_hour" required>
                <option value="">Hour</option>
                <% for(int h=1; h<=12; h++) { %>
                    <option value="<%= h %>"><%= h %></option>
                <% } %>
            </select>
            <select name="show_minute" required>
                <option value="">Minute</option>
                <% for(int m=0; m<60; m+=5) { %>
                    <option value="<%= (m<10 ? "0"+m : m) %>"><%= (m<10 ? "0"+m : m) %></option>
                <% } %>
            </select>
            <select name="show_ampm" required>
                <option value="">AM/PM</option>
                <option value="AM">AM</option>
                <option value="PM">PM</option>
            </select>
        </div>

        <label>Available Seats</label>
        <input type="number" name="available_seats" required>

        <button type="submit">Add Showtime</button>
    </form>

    <a href="adminDashboard.html">Back to Dashboard</a>
</div>
        
<script>
    const params = new URLSearchParams(window.location.search);
    if (params.get("success") === "1") {
        alert("Successfully added");
    }
    history.pushState(null, null, location.href);
    window.onpopstate = function () {
        location.href = "adminDashboard.html"; // Back pe home open ho
    };
</script>
</body>
</html>
