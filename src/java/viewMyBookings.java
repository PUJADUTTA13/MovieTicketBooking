import java.io.*;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/viewMyBookings")
public class viewMyBookings extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // 🔐 Login check
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect("login.html");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<String[]> bookings = new ArrayList<>();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            String sql =
              "SELECT b.id, m.movie_name, t.theatre_name, " +
              "s.show_date, s.show_time, b.seats_booked, b.status " +
              "FROM bookings b " +
              "JOIN showtimes s ON b.showtime_id = s.id " +
              "JOIN movies m ON s.movie_id = m.id " +
              "JOIN theatres t ON s.theatre_id = t.id " +
              "WHERE b.user_id = ? " +
              "ORDER BY b.booking_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                bookings.add(new String[]{
                    rs.getString(1), // booking id
                    rs.getString(2), // movie
                    rs.getString(3), // theatre
                    rs.getString(4), // date
                    rs.getString(5), // time
                    rs.getString(6), // seats
                    rs.getString(7)  // status
                });
            }

            req.setAttribute("bookings", bookings);
            RequestDispatcher rd = req.getRequestDispatcher("myBookings.jsp");
            rd.forward(req, res);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
