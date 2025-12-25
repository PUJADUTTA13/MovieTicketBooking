<%@ page import="java.sql.ResultSet" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Movie</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: linear-gradient(120deg, #141E30, #243B55);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .card {
            background: #fff;
            width: 420px;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
        }

        label {
            font-weight: bold;
            margin-top: 12px;
            display: block;
            color: #444;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            border-radius: 6px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        button {
            width: 100%;
            margin-top: 20px;
            padding: 12px;
            background: #ff4757;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            cursor: pointer;
            transition: 0.3s;
        }

        button:hover {
            background: #e84118;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 18px;
            text-decoration: none;
            font-weight: bold;
            color: #2563eb;
        }

        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>

<div class="card">
    <h2>Add New Movie</h2>

    <form action="addMovie" method="post">

        <label>Movie Name</label>
        <input type="text" name="movie_name" required placeholder="Enter movie name">

        <label>Duration (minutes)</label>
        <input type="number" name="duration" required placeholder="e.g. 150">

        <label>Language</label>
        <input type="text" name="movie_language" placeholder="Hindi / English / Tamil">

        <label>Select Theatre</label>
        <select name="theatre_id" required>
            <option value="">-- Select Theatre --</option>

            <%
                ResultSet rs = (ResultSet) request.getAttribute("theatres");
                if (rs != null) {
                    while (rs.next()) {
            %>
                <option value="<%= rs.getInt("id") %>">
                    <%= rs.getString("theatre_name") %>
                </option>
            <%
                    }
                }
            %>
        </select>

        <button type="submit">Add Movie</button>
    </form>

    <!-- ? Back to Dashboard -->
    <a href="adminDashboard.html" class="back-link">Back to Dashboard</a>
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
