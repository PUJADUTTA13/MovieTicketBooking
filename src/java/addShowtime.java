import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addShowtime")
public class addShowtime extends HttpServlet {

    // =======================
    // PAGE LOAD (GET)
    // =======================
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> movies = new ArrayList<>();    // movie_id, movie_name, theatre_id
        List<String[]> theatres = new ArrayList<>();  // theatre_id, theatre_name

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "manager");

            // Movies
            PreparedStatement ps1 = con.prepareStatement(
                    "SELECT id, movie_name, theatre_id FROM Movies ORDER BY movie_name");
            ResultSet rs1 = ps1.executeQuery();
            while (rs1.next()) {
                movies.add(new String[]{
                        rs1.getString("id"),
                        rs1.getString("movie_name"),
                        rs1.getString("theatre_id")
                });
            }

            // Theatres
            PreparedStatement ps2 = con.prepareStatement(
                    "SELECT id, theatre_name FROM Theatres ORDER BY theatre_name");
            ResultSet rs2 = ps2.executeQuery();
            while (rs2.next()) {
                theatres.add(new String[]{
                        rs2.getString("id"),
                        rs2.getString("theatre_name")
                });
            }

            con.close();

            request.setAttribute("movies", movies);
            request.setAttribute("theatres", theatres);

            RequestDispatcher rd = request.getRequestDispatcher("addShowtime.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =======================
    // FORM SUBMIT (POST)
    // =======================
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int movieId = Integer.parseInt(request.getParameter("movie_id"));
            int theatreId = Integer.parseInt(request.getParameter("theatre_id"));
            Date showDate = Date.valueOf(request.getParameter("show_date"));

            // 🔥 AM / PM TIME (IMPORTANT FIX)
            String hour = request.getParameter("show_hour");
            String minute = request.getParameter("show_minute");
            String ampm = request.getParameter("show_ampm");

            // combine → 10:30 AM
            String showTime = hour + ":" + minute + " " + ampm;

            int availableSeats = Integer.parseInt(request.getParameter("available_seats"));

            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "manager");

            String sql = "INSERT INTO Showtimes " +
                         "(movie_id, theatre_id, show_date, show_time, available_seats) " +
                         "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, movieId);
            ps.setInt(2, theatreId);
            ps.setDate(3, showDate);
            ps.setString(4, showTime);     // ✅ NOT NULL now
            ps.setInt(5, availableSeats);

            ps.executeUpdate();
            con.close();

            // ✅ SUCCESS POPUP
            response.sendRedirect("addShowtime?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
